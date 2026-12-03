# Company module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api` | `BusinessException`, `@LogClass`, REST error contracts |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}`, `user-adapter-{model,api}` | `AbstractQueryBuilderV2`, `CreationAudit`/`ModificationAudit`, `SyncedUserAdapterService` |
| In-repo `lib/` | `unit-test`, `security-adapter-mock`, `user-adapter-mock` | Unit and isolated company-isolation tests |
| In-repo `platform/` | `user-api`, `catalog-api` | `User` base identity, canonical `Field`/`Skill`/`Qualification`/`JobTemplate` |
| In-repo (legacy coupling) | `post` | `employerController` directly injects `postService` for `/post`, `/postWithJob`, `/updatePost`, `/deletePost`, `/findAllPosts` |
