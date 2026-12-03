# Catalog module — Sequence Diagrams

## 1. Field Browsing with Cross-Module `CompanyCatalogExclusionProvider` SPI

```mermaid
sequenceDiagram
    actor Admin as Company Admin (220001)
    participant Ctrl as FieldControllerImpl
    participant Svc as FieldServiceImpl
    participant SPI as CompanyCatalogExclusionProvider (Optional SPI)
    participant QB as FieldQueryBuilder (AbstractQueryBuilderV2)

    Admin->>Ctrl: GET /api/v1/catalog/fields?availableForCompany=true&page=0&size=20
    Ctrl->>Svc: getFields(query, availableForCompany=true, page, size)
    Svc->>SPI: getExcludedFieldIdsForCurrentCompany()
    SPI-->>Svc: Set<Long> of fields already configured in cmp_company_field
    Svc->>QB: selectAllByFilters(FieldSearchFilter with excludeIds & isDeleted=false)
    QB-->>Svc: Filtered Field list ordered by Title
    Ctrl-->>Admin: 200 OK List<FieldVTO>
```

## 2. Create Canonical Job Template with Validated 3NF Catalog References

```mermaid
sequenceDiagram
    actor Admin as Catalog Manager (220002)
    participant Ctrl as JobTemplateControllerImpl
    participant Svc as JobTemplateServiceImpl
    participant FieldSvc as FieldServiceImpl
    participant SkillSvc as SkillServiceImpl
    participant QualSvc as QualificationServiceImpl
    participant Repo as JobTemplateRepository / Join Repos

    Admin->>Ctrl: POST /api/v1/catalog/job-templates (JobTemplateDTO)
    Ctrl->>Svc: createJobTemplate(dto)
    Svc->>FieldSvc: getFieldValidated(dto.fieldId)
    Svc->>SkillSvc: getSkillsValidated(dto.skillIds)
    Svc->>QualSvc: getQualificationsValidated(dto.qualificationIds)
    Svc->>Repo: save JobTemplate + JobTemplateSkill[] + JobTemplateQualification[]
    Ctrl-->>Admin: 201 Created JobTemplateVTO (with resolved skills & qualifications)
```
