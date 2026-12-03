# LinkedIn Post — Phase 3: Decoupling Multi-Tenant Companies & Catalog via the SPI Pattern

## Post Copy

> How do you let a **Catalog** browsing endpoint exclude items already configured by the caller's **Company**—*without creating a circular dependency between `catalog` and `company`?*
>
> That was the core architectural puzzle in **Phase 3** (`platform/catalog` prefix `22` & `platform/company` prefix `23`).
>
> Here is how we engineered it cleanly:
>
> - **Inversion of Control via SPI (`CompanyCatalogExclusionProvider`):** `catalog-api` defines an optional service provider interface (`getExcludedFieldIdsForCurrentCompany()`), and `company-core` supplies the implementation querying `cmp_company_field`. `catalog-core` injects `ObjectProvider<CompanyCatalogExclusionProvider>` so `GET /api/v1/catalog/fields?availableForCompany=true` filters cleanly at SQL query time while keeping `catalog` completely independent of `company`!
> - **Cross-Module Identity via Facade (`UserAccountService`):** `company-core` provisions, updates, and deactivates employer user accounts exclusively through `user-api`'s `UserAccountService`, keeping `usr_*` persistence encapsulated and blocking deleted employers on signin (`403 AUTH-0003`).
> - **Squashing Silent Legacy Bugs:** Fixed a notorious legacy bug in `findComapnyFields` where `jobSkillDTO.stream().filter(...)` lacked a terminal `.toList()` operation—meaning every company field job returned an empty `skillsName` list!
> - **Strict Multi-Tenant Isolation:** Every mutation on company fields or provisioned employers verifies `companyAdmin.id == callerCompany.id`, rejecting cross-tenant attempts with `403 COMPANY-0003` (`COMPANY_ACCESS_DENIED`).
>
> Clean dependency graphs aren't academic—they keep builds fast, tests isolated, and tenant boundaries airtight.
>
> #Java #SpringBoot #DependencyInversion #MultiTenancy #DesignPatterns #SoftwareEngineering

---

## Presentation Diagram 1 — Breaking Cyclic Module Dependencies with SPI

```mermaid
flowchart LR
    CAT["platform/catalog\n(FieldServiceImpl)"] -- "calls optional SPI" --> SPI["<<interface>>\nCompanyCatalogExclusionProvider\n(in catalog-api)"]
    CMP["platform/company\n(CompanyCatalogExclusionProviderImpl)"] -. "implements" .-> SPI
    CMP -- "provisions/disables employer users via" --> USR["<<interface>>\nUserAccountService\n(in user-api)"]
    USR --> UIMPL["UserAccountServiceImpl\n(in user-core)"]
```

## Presentation Diagram 2 — Multi-Tenant Governance & Employer Provisioning Flow

```mermaid
sequenceDiagram
    actor AdminA as Company A Admin (230001/230002)
    actor AdminB as Company B Admin (Cross-Tenant)
    participant EmpCtrl as EmployerControllerImpl
    participant EmpSvc as EmployerServiceImpl
    participant UsrSvc as UserAccountService
    participant Broker as Artemis MQ

    AdminA->>EmpCtrl: POST /api/v1/companies/me/employers (fieldIds)
    EmpCtrl->>EmpSvc: provisionEmployer(req)
    EmpSvc->>UsrSvc: provisionUser(ROLE_EMPLOYER) -> usr_user
    EmpSvc->>EmpSvc: Validate fieldIds owned by Company A
    EmpSvc->>Broker: Emit EMPLOYER_PROVISIONED (230301)
    EmpCtrl-->>AdminA: 201 Created EmployerVTO

    AdminB->>EmpCtrl: DELETE /api/v1/companies/me/employers/{empAId}
    EmpSvc->>EmpSvc: cmp_employer.company_admin_id != AdminB.id
    EmpCtrl-->>AdminB: 403 Forbidden (COMPANY-0003)
```
