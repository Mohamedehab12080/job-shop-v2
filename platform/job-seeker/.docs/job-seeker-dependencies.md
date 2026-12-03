# Job Seeker module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api` | `BusinessException`, `@LogClass`, REST error contracts |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}`, `user-adapter-{model,api}` | `AbstractQueryBuilderV2`, `CreationAudit`/`ModificationAudit`, `SyncedUserAdapterService` |
| In-repo `lib/` | `unit-test`, `security-adapter-mock`, `user-adapter-mock` | Unit & isolated seeker slice tests |
| In-repo `platform/` | `user-api`, `catalog-api` | `User` base identity, canonical `Skill` & `Qualification` lookup |
| In-repo (legacy coupling) | `post`, `application`, `matching` | Legacy `jobSeekerService` (1,596 lines) mixes seeker profile CRUD with post matching, Flask AI calls, and application submission |
