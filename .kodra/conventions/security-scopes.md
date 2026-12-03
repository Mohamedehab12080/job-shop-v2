# Security & RBAC conventions

Powered by in-repo `lib/security` (`security-adapter-api`, `security-adapter-core`, `_test/security-adapter-mock`), `lib/session`, and `lib/rest`.

## 1. Roles & Hierarchy

Canonical roles in `UserRole` (`@Enumerated(EnumType.STRING)`):
- `ROLE_ADMIN` — Company Administrator (company profile, standardized company fields, employer provisioning)
- `ROLE_EMPLOYER` — Recruiter / Employer (job posts in assigned fields, application review)
- `ROLE_JOB_SEEKER` — Candidate (skill/qualification inventory, ranked feeds, AI recommendations, applications)

`RoleHierarchy`: `ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`.

## 2. `lib/security` Filter Chain, JWT & Error Responses (`common lib` #12–#13)

- `SecurityConfiguration` + `AuthenticationRESTFilter` (from `lib/security`) validate JWT Bearer tokens, populate `ThreadLocalRequestContext` (`USER_ID`, `USERNAME`, `ROLES_IDS`) + SLF4J `MDC` (`lib/session`), and clear context at request end.
- **Signing & Claims:** `JWTServiceImpl` uses externalized `${JWT_SECRET}` (`jjwt-gson` / `jjwt`), embeds `sub`, `userId`, `roles`, `scopes`, and `purpose` (`SESSION` vs `PASSWORD_RESET`), and rejects non-`Bearer ` headers cleanly.
- **Unified Filter-Chain CORS & ErrorVTO Responses (`common lib` `motair-8569` Concern #13):**
  - Unauthenticated / invalid / expired token -> `401 Unauthorized` JSON `ErrorVTO` (`JWT_TOKEN-0005`) with CORS headers applied at the security filter chain.
  - Authenticated but missing required `@Secured` scope -> `403 Forbidden` JSON `ErrorVTO` (`JWT_TOKEN-0006`).
- **Log Masking (`lib/logger` Concern #11):** `InputOutputLogAspect` replaces JWTs and `Authorization` headers with `<hidden>` in DEBUG logs.

## 3. Scope Prefixes & Ownership

Every controller method declares `@Secured({SecurityAPIScopes.SC_*})` using the owning module's `PP00NN` prefix (`21`–`28`):

| Module | Prefix (`PP`) | Example Scopes |
|---|---|---|
| `user` | `21` | `210001` (`READ_SELF`), `210002` (`UPDATE_CONTACTS`), `210003` (`FOLLOW_USER`) |
| `catalog` | `22` | `220001` (`READ_CATALOG`), `220002` (`MANAGE_CATALOG`) |
| `company` | `23` | `230001` (`MANAGE_COMPANY_FIELDS`), `230002` (`PROVISION_EMPLOYER`), `230003` (`EMPLOYER_SELF`) |
| `job-seeker` | `24` | `240001` (`MANAGE_SEEKER_PROFILE`), `240002` (`MANAGE_SEEKER_SKILLS`) |
| `post` | `25` | `250001` (`CREATE_POST`), `250002` (`MANAGE_OWN_POST`), `250003` (`READ_POST`) |
| `application` | `26` | `260001` (`SUBMIT_APPLICATION`), `260002` (`REVIEW_APPLICATIONS`) |
| `matching` | `27` | `270001` (`READ_MATCHED_FEED`), `270002` (`REQUEST_AI_RECOMMENDATION`), `270003` (`RETRAIN_AI_MODEL`) |
| `notification` | `28` | `280001` (`READ_OWN_NOTIFICATIONS`) |

- **Resource Ownership:** Services always read the caller via `SyncedUserAdapterService.getCurrentUserId()` / `RequestContext` and verify ownership before any mutation or private read.
- **Isolated Testing:** Module test services may enable `@ImportSecurityAdapterMock` + `@ImportUserAdapterMock` (`lib/`), authenticating with `Bearer <username>` from `MockUsers` (never enabled in deployed profiles).

## Recipe

1. Insert `usr_scope` and `usr_role_scope` rows in `<module>/_liquibase/changes/user/cs-YYYY-MM-DD-N.xml`.
2. Declare `SC_*` constants in `<module>-core/.../controller/config/SecurityAPIScopes.java` and annotate controller methods with `@Secured`.
3. Enforce ownership checks in `<module>-core` services and test `401`, `403`, and cross-tenant rejection.
