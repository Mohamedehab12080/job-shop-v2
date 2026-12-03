# Company module — Sequence Diagrams

## 1. Company Field Configuration (`skillNames` Fix) & Employer Provisioning (`EmployerServiceImpl`)

```mermaid
sequenceDiagram
    actor Admin as Company Admin
    participant Ctrl as CompanyFieldControllerImpl / EmployerControllerImpl
    participant CFSvc as CompanyFieldServiceImpl
    participant EmpSvc as EmployerServiceImpl
    participant UsrSvc as UserAccountService (user-api)
    participant CatSvc as Catalog Services (Skill/Qual/JobTemplate)
    participant Repo as Company Repositories
    participant Broker as MQClientService

    Admin->>Ctrl: POST /api/v1/companies/me/fields (fieldId, skillIds, qualIds, jobTemplateIds)
    Ctrl->>CFSvc: createCompanyField(req)
    CFSvc->>CatSvc: validate Field, Skills, Qualifications, JobTemplates
    CFSvc->>Repo: save CompanyField + join records
    Ctrl-->>Admin: 201 CompanyFieldVTO

    Admin->>Ctrl: GET /api/v1/company-fields/{fieldId}/jobs
    Ctrl->>CFSvc: getCompanyFieldJobs(fieldId)
    CFSvc->>CatSvc: getSkillNamesByJobTemplateId(tplId) -> terminal .toList()
    Ctrl-->>Admin: 200 List<CompanyFieldJobVTO> (populated skillNames)

    Admin->>Ctrl: POST /api/v1/companies/me/employers (ProvisionEmployerRequest)
    Ctrl->>EmpSvc: provisionEmployer(req)
    EmpSvc->>UsrSvc: provisionUser(name, email, pass, ROLE_EMPLOYER, address, contacts)
    EmpSvc->>Repo: verify companyFieldIds belong to admin -> save Employer, EmployerProfile, EmployerFields
    EmpSvc->>Broker: sendTransactionalMessage(EMPLOYER_PROVISIONED 230301)
    Ctrl-->>Admin: 201 Created EmployerVTO
```

## 2. Cross-Tenant Isolation (`403 COMPANY-0003`) & Soft-Delete Account Lockout

```mermaid
sequenceDiagram
    actor AdminB as Company B Admin (Unauthorized Tenant)
    actor AdminA as Company A Admin (Owner)
    participant Ctrl as EmployerControllerImpl / CompanyFieldControllerImpl
    participant Svc as EmployerServiceImpl
    participant UsrSvc as UserAccountServiceImpl

    AdminB->>Ctrl: DELETE /api/v1/companies/me/employers/{empAId}
    Ctrl->>Svc: deleteEmployer(empAId)
    Svc->>Svc: assertEmployerOwnedByCompany(empA, adminB.id) -> mismatch
    Ctrl-->>AdminB: 403 Forbidden (COMPANY-0003 COMPANY_ACCESS_DENIED)

    AdminA->>Ctrl: DELETE /api/v1/companies/me/employers/{empAId}
    Ctrl->>Svc: deleteEmployer(empAId)
    Svc->>Svc: clear EmployerFields & soft-delete Employer
    Svc->>UsrSvc: softDeleteUser(empA.userId) -> set isEnabled=false, isDeleted=true
    Ctrl-->>AdminA: 200 CompanyStatusVTO (subsequent signin blocked with 403 AUTH-0003)
```
