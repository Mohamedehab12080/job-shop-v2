# Company module — Sequence Diagrams

## Company Field Governance & Employer Provisioning (Thesis Appendix A.6–A.7)

```mermaid
sequenceDiagram
    actor Admin as Company Admin
    participant Ctrl as CompanyControllerImpl
    participant Svc as CompanyServiceImpl
    participant Repo as CompanyRepository

    Admin->>Ctrl: POST /api/v1/companies/me/fields (fieldId, skills, qualifications)
    Ctrl->>Svc: createCompanyField(adminId, dto)
    Svc->>Repo: existsByAdminAndField(adminId, fieldId)
    Svc->>Repo: save(CompanyField + skills + qualifications)
    Ctrl-->>Admin: 201 Created

    Admin->>Ctrl: POST /api/v1/companies/me/employers (employerDto, companyFieldIds)
    Ctrl->>Svc: provisionEmployer(adminId, dto)
    Svc->>Repo: verify companyFieldIds belong to adminId
    Svc->>Repo: save(Employer + EmployerFields)
    Ctrl-->>Admin: 201 Created
```
