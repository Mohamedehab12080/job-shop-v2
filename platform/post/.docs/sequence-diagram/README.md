# Post module — Sequence Diagrams

## 1. Publishing a Job Post (`createPost`) with Field Authorization & `POST_PUBLISHED` Event

```mermaid
sequenceDiagram
    actor Emp as Employer (ROLE_EMPLOYER)
    participant Ctrl as PostControllerImpl
    participant Svc as PostServiceImpl
    participant EmpSvc as EmployerService (company-api)
    participant CatSvc as Catalog Services (JobTemplate/Skill/Qual)
    participant Repo as Post / PostField / Skill / Qual Repos
    participant Broker as MQClientService (Artemis)

    Emp->>Ctrl: POST /api/v1/posts (PostDTO: companyFieldId, jobTemplateId?, skillIds?)
    Ctrl->>Svc: createPost(dto) (@Secured 250001)
    Svc->>EmpSvc: getEmployerByUserIdValidated(callerId)
    Svc->>EmpSvc: assertEmployerAuthorizedForCompanyField(empId, companyFieldId)
    alt Employer not assigned to field
        Svc-->>Emp: 400 Bad Request (POST-0003 EMPLOYER_FIELD_NOT_ASSIGNED)
    else Authorized
        opt jobTemplateId provided and skillIds empty
            Svc->>CatSvc: inherit template skills & qualifications
        end
        Svc->>Repo: persist Post + PostField + 3NF PostSkill[] + PostQualification[]
        Svc->>Broker: sendTransactionalMessage(POST_PUBLISHED 250101)
        Ctrl-->>Emp: 201 Created PostVTO
    end
```

## 2. Multi-Criteria Paginated Search (`PostQueryBuilder`) & Cross-Tenant Delete (`403 POST-0002`)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (250003)
    actor AdminB as Other Company Admin
    participant Ctrl as PostControllerImpl
    participant Svc as PostServiceImpl
    participant QB as PostQueryBuilder (AbstractQueryBuilderV2)
    participant Broker as MQClientService

    Seeker->>Ctrl: POST /api/v1/posts/search (title, location, fieldId, createdDate)
    Ctrl->>Svc: searchPosts(req)
    Svc->>Svc: LocalDate.parse(createdDate) -> CreationFilter (or 400 POST_SEARCH-0001)
    Svc->>QB: selectAllByFilters(PostSearchFilter) & countAllByFilters(...)
    Ctrl-->>Seeker: 200 OK PostSearchPageVTO

    AdminB->>Ctrl: DELETE /api/v1/posts/{postId}
    Ctrl->>Svc: deletePost(postId) (@Secured 250002)
    Svc->>Svc: assertCallerOwnsPost(post) -> companyAdminId != adminB.id
    Ctrl-->>AdminB: 403 Forbidden (POST-0002 POST_OWNERSHIP_DENIED)

    Note over Emp,Broker: When owning Employer or Company Admin deletes the post:
    Svc->>Svc: softDelete Post (state=CLOSED, isActive=false, isDeleted=true)
    Svc->>Broker: sendTransactionalMessage(POST_DELETED 250102)
```
