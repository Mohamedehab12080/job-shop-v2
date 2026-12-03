# LinkedIn Post — Phase 4: Splitting a 1,596-Line God Service & Normalizing Job Posts to 3NF

## Post Copy

> Legacy **Job Seeker** and **Post** modules held some of the hardest technical debt in the entire **Job Shop** repository:
> - A **1,596-line `jobSeekerService`** mixing profile CRUD, matching math, HTTP Flask calls, and applications.
> - **Two duplicate CV entity graphs** (`CVFile` and `jobSeekerCVFile`) storing identical concepts.
> - **An inverted security bug (`!user.getUserType().equals(Role.jobSeeker)`)** that routed Employers instead of Job Seekers into skill-matching—while allowing any Company to delete another Company's job posts!
> - **Controller handler methods marked `private`**, denormalized comma-style `post_field.skills` lists, and `LocalDateTime.parse` crashing at runtime on `"yyyy-MM-dd"` search filters.
>
> In **Phase 4**, we rebuilt both domains into crisp PIMS-standard modules (`platform/job-seeker` `24` & `platform/post` `25`):
>
> 1. **Single-Responsibility Decomposition & Unified CVs:** Split candidate concerns into `JobSeekerProfileService`, `JobSeekerInventoryService`, and `JobSeekerCvService`, unifying duplicate CV tables into `js_job_seeker_cv` with strict JWT ownership (`403 JOB_SEEKER_SKILL-0002`).
> 2. **Third Normal Form (`3NF`) Job Posts:** Normalized post requirements into `pst_post`, `pst_post_field`, `pst_post_skill`, and `pst_post_qualification` (inheriting skills & qualifications from `JobTemplate` when provided) and eliminated `FetchType.EAGER` and `@Formula` N+1 subqueries.
> 3. **Type-Safe JPA Metamodel Search:** Replaced broken native `postSpecification` code with `PostQueryBuilder extends AbstractQueryBuilderV2` and `LocalDate.parse` (`yyyy-MM-dd` -> `CreationFilter`), returning `400 POST_SEARCH-0001` cleanly on invalid dates.
> 4. **Employer Field Governance & Live AI Sync Events:** Publishing a post verifies `EmployerService.assertEmployerAuthorizedForCompanyField(...)` (`400 POST-0003` if unassigned) and emits **`POST_PUBLISHED` (`250101`)** / **`POST_DELETED` (`250102`)** so the Phase 1 AI recommender stays synchronized.
>
> Verified across **30 automated tests** (`sql-db-adapter-core`, `user-core`, `notification-core`, `catalog-core`, `company-core`, `job-seeker-core`, `post-core`, plus `ai-service` pytest) running with real Liquibase migrations & `ddl-auto=validate`!
>
> #CleanArchitecture #DatabaseDesign #3NF #SpringDataJPA #ModularMonolith #TechDebt

---

## Presentation Diagram 1 — Legacy God-Service Decomposition into Phase 4 Bounded Modules

```mermaid
flowchart LR
    subgraph Legacy["Legacy Coupling"]
        GS["jobSeekerService.java (1,596 lines)\nProfile + CVFile + jobSeekerCVFile + Apply + Flask ML"]
        PC["postCotroller.java\nPrivate methods + Inverted Role + String skills/quals"]
    end

    subgraph Modern["Phase 4 Modular Boundaries"]
        JS["platform/job-seeker (24, js_*)\nProfileSvc | InventorySvc | Unified CvSvc"]
        PST["platform/post (25, pst_*)\n3NF Posts + PostQueryBuilder + Field Auth"]
        FUT["Phase 5: application (26) + matching (27)"]
    end

    JS -- "validates skills & qualifications" --> CAT["catalog-api (22)"]
    PST -- "checks assigned companyField & employer" --> CMP["company-api (23)"]
    PST -- "emits POST_PUBLISHED (250101) / POST_DELETED (250102)" --> MQ["Artemis MQ -> Phase 5 AI Sync"]
```

## Presentation Diagram 2 — End-to-End 3NF Job Post Publishing, Search & Isolation Sequence

```mermaid
sequenceDiagram
    actor Emp as Employer (250001)
    actor AdminB as Unauthorized Company B
    actor Seeker as Job Seeker (250003)
    participant Ctrl as PostControllerImpl
    participant Svc as PostServiceImpl
    participant EmpSvc as EmployerService (company-api)
    participant QB as PostQueryBuilder
    participant MQ as Artemis MQ

    Emp->>Ctrl: POST /api/v1/posts (companyFieldId, jobTemplateId)
    Ctrl->>Svc: createPost(dto)
    Svc->>EmpSvc: assertEmployerAuthorizedForCompanyField(empId, companyFieldId)
    Svc->>Svc: Persist pst_post + pst_post_field + 3NF pst_post_skill/qual
    Svc->>MQ: sendTransactionalMessage(POST_PUBLISHED 250101)
    Ctrl-->>Emp: 201 PostVTO

    Seeker->>Ctrl: POST /api/v1/posts/search (fieldId, createdDate="2026-12-03")
    Ctrl->>Svc: searchPosts(req)
    Svc->>QB: Metamodel Query + CreationFilter (no DateTimeParseException)
    Ctrl-->>Seeker: 200 PostSearchPageVTO

    AdminB->>Ctrl: DELETE /api/v1/posts/{postId}
    Ctrl->>Svc: assertCallerOwnsPost() -> mismatch
    Ctrl-->>AdminB: 403 Forbidden (POST-0002 POST_OWNERSHIP_DENIED)
```
