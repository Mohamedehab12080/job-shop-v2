# User module — Dependencies

## Target In-Repo `lib/` Dependencies

| Artifact (`com.jobshop.lib.*`) | Layer Used | Purpose |
|---|---|---|
| `common-{model,api}` | `user-model`, `user-core` | `Domains`, `Events`, `Errors`, `BusinessException`, `ValidateService` |
| `security-adapter-api` | `user-core` | `JWTService`, `SecurityService`, `@Secured` scope enforcement |
| `user-adapter-{model,api}` | `user-model`, `user-core` | `SyncedUser` (`usr_user`), `CreationAudit`/`ModificationAudit`, `SyncedUserAdapterService` |
| `sql-db-adapter-{model,api,core}` | `user-{model,repository}` | `AbstractQueryBuilderV2`, `SearchFilter`, `Activation`, `SoftDeletion`, `AuditEventListener` |
| `rest-adapter-{model,api}` | `user-core` | `RESTGlobalExceptionHandler` error contracts |
| `session-manager-api`, `logger-adapter-api` | `user-core` | `RequestContext`, `@LogClass` |
| `service-context-api`, `mq-adapter-api` | `user-core` | `USER_REGISTERED` / `PASSWORD_RESET_REQUESTED` event publishing |
| `unit-test`, `security-adapter-mock`, `user-adapter-mock` | `test` | Unit & isolated security slice tests |

## Legacy Coupling Note
In the legacy monolith, [`authController`](../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/controllers/authController.java) and [`realUserController`](../../../src/main/java/com/example/JOBSHOP/JOBSHOP/User/realUserController.java) inject `jobSeekerServiceInterface` and `companyAdministratorServiceInterface` directly. In the target architecture, `user` exposes `user-api` and publishes onboarding hooks or lets `company` / `job-seeker` handle specialized signup endpoints.
