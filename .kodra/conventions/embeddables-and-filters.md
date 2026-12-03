# Embeddable entities & query-builder filter conventions

Adopted from `D:\Projects\common lib\.algoora\kodra\conventions\embeddables.md` and `embeddable-filters.md`. Every entity and `AbstractQueryBuilderV2` subclass in Job Shop reuses `lib/sql-db-adapter` and `lib/user-adapter` embeddables instead of duplicating columns or `QBCondition` boilerplate.

## 1. Shared Embeddables

| Embeddable | Defining `lib/` Module | Database Columns | Generated TO / VTO |
|---|---|---|---|
| `Title` | `sql-db-adapter-model` | `title_en`, `title_ar` (or `@AttributeOverride` for single-language legacy columns) | `TitleTO` (`common.yaml`) |
| `Description` | `sql-db-adapter-model` | `description_en`, `description_ar` | `DescriptionTO` (`common.yaml`) |
| `Activation` | `sql-db-adapter-model` | `is_active` | `Boolean isActive` |
| `SoftDeletion` | `sql-db-adapter-model` | `is_deleted` | `Boolean isDeleted` |
| `CreationAudit` | `user-adapter-model` | `created_on`, `created_by_id` (-> `SyncedUser`) | `CreationVTO` (`user-adapter.yaml`) |
| `ModificationAudit` | `user-adapter-model` | `last_modified_on`, `last_modified_by_id` (-> `SyncedUser`) | `ModificationVTO` (`user-adapter.yaml`) |

### Rules
- Name embedded fields with the embeddable's `ATTRIBUTE_NAME` constant (`title`, `description`, `activation`, `softDeletion`, `creation`, `lastModification`) so `AbstractQueryBuilderV2` metamodel paths work automatically.
- Initialize defaults with `@Builder.Default`:
  ```java
  @Embedded @Builder.Default private Activation activation = new Activation();
  @Embedded @Builder.Default private SoftDeletion softDeletion = new SoftDeletion();
  ```
- Implement `CreationAudited` / `ModificationAudited`; `AuditEventListener` (registered by `@ImportSQLDBAdapter`) fills audit columns automatically via `SyncedUserAdapterService.getCurrentUserId()` (never set them in services or mappers, and never declare `@EntityListeners`).
- Activate/deactivate/soft-delete via the embeddable setter (`entity.getSoftDeletion().setIsDeleted(true)`), which enforces state invariants (`ALREADY_ACTIVATED`, `ALREADY_DEACTIVATED`, `ALREADY_DELETED`, `ALREADY_NOT_DELETED` under `SQLDatabaseAdapterErrors` prefix `12`).
- Check title changes via `entity.getTitle().isTitleChanged(titleEn, titleAr)` before running uniqueness checks on updates.

## 2. Embeddable Search Filters (`sql-db-adapter`)

| Filter Class (`model.filter`) | Interface (`model.interfaces`) | Builder Interface | `AbstractQueryBuilderV2` Helper |
|---|---|---|---|
| `TitleFilter` (`titleEn`, `titleAr`, `titleSearch`) | `TitleFiltered` | `TitleFilteredBuilder<B>` | `addTitleFilters(conditions, filters)` |
| `CreationFilter` (`createdOnFrom`, `createdOnTo`, `createdById`) | `CreationFiltered` | `CreationFilteredBuilder<B>` | `addCreationFilters(conditions, filters)` |
| `ModificationFilter` (`lastModifiedOnFrom`, `lastModifiedOnTo`, `lastModifiedById`) | `ModificationFiltered` | `ModificationFilteredBuilder<B>` | `addModificationFilters(conditions, filters)` |
| `Boolean isActive` | `ActivationFiltered` | — | `addActivationFilters(conditions, filters)` |
| `Boolean isDeleted` | `SoftDeletionFiltered` | — | `addSoftDeletionFilters(conditions, filters)` |

- Never reuse reserved placeholder names (`titleEn`, `titleAr`, `titleSearch`, `createdOnFrom`, `createdOnTo`, `createdById`, `lastModifiedOnFrom`, `lastModifiedOnTo`, `lastModifiedById`, `isActive`, `isDeleted`) for custom conditions in a subclass query builder.
- Use alias overloads (`addCreationFilters(ALIAS, conditions, filters)`) when filtering joined entities.
- Every query-builder path uses the Hibernate JPA Metamodel (`hibernate-jpamodelgen`: `path(Post_.TITLE, Title_.TITLE_EN)`, `path(JobSeekerCv_.JOB_SEEKER, JobSeeker_.ID)`), **never** string literals `"item.xyz"`.
- Filter lookups (`selectById` active checks, unique field lookups, foreign-key list queries, `exists`/`count` checks) are implemented in `*RepositoryImpl` via `<X>SearchFilter` + `<X>QueryBuilder` (`selectAllByFilters` / `countAllByFilters`), rather than derived Spring Data `findBy*` / `existsBy*` / `countBy*` methods on `*JPARepository`.

## Recipe

1. Embed `CreationAudit`, `ModificationAudit`, `Activation`, `SoftDeletion` (and `Title`/`Description` where applicable) using their `ATTRIBUTE_NAME`s.
2. Implement `CreationAudited` / `ModificationAudited` on audited entities.
3. Have `<X>SearchFilter extends SearchFilter<OrderByAttributes>` implement the relevant `*Filtered` interfaces and `*FilteredBuilder` on its `@SuperBuilder`.
4. Delegate standard conditions in `<X>QueryBuilder` to `super.add*Filters(conditions, filters)`.
