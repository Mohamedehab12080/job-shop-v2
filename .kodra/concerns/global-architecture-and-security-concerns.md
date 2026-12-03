# Global architecture & security concerns

Cross-cutting findings observed during the full scan of `D:\BOB Projects\Graduation Project` and the integration review of `D:\Projects\common lib`.

## 1. [Pending] Hardcoded secrets in source control
- **Severity:** High | **Confidence:** High
- **Targets:**
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/JwtConstant.java:5`
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/config/mailSenderConfig.java:19-20`
  - `src/main/resources/application.properties:3-4`
- **Issue:** The JWT HMAC signing key, Gmail SMTP username/app-password, and MySQL database password are committed directly in source files.
- **Recommendation:** Rotate all exposed credentials immediately; bind `JWT_SECRET`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `DB_USERNAME`, and `DB_PASSWORD` from environment variables in `jobshop/config/<profile>/`.

## 2. [Pending] Broken JWT authorities and unguarded Bearer parsing
- **Severity:** High | **Confidence:** High
- **Targets:**
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/jwtProvider.java:20-29,42-57`
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/JwtTokenValidator.java:39-57`
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/userRegistrationSecurityConfig.java:163-167`
- **Issue:** `jwtProvider.generateToken` omits `authorities`, `JwtTokenValidator` parses `"null"` and calls `jwt.substring(7)` without checking `"Bearer "`, and `RoleHierarchyImpl` uses `"Admin > Employer > jobSeeker"` without `ROLE_` prefixes.
- **Recommendation:** Replace custom filter boilerplate with in-repo `lib/security` (`JWTServiceImpl`, `AuthenticationRESTFilter`, `SecurityErrorResponses` returning `ErrorVTO` `401 JWT_TOKEN-0005` / `403 JWT_TOKEN-0006` with filter-chain CORS) and enforce `ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`.

## 3. [Pending] Missing ownership and tenant isolation checks
- **Severity:** High | **Confidence:** High
- **Targets:**
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Post/controller/postCotroller.java:152-255`
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/controller/jobSeekerRestController.java:148-251,270-285`
  - `src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/controller/employerController.java:247-298`
- **Issue:** Protected endpoints verify only that a user is non-null or not `Role.jobSeeker`, allowing cross-company mutations and arbitrary user-ID access.
- **Recommendation:** Read caller identity via `lib/user-adapter`'s `SyncedUserAdapterService.getCurrentUserId()` / `lib/session`'s `RequestContext`, enforce `@Secured` scopes, and verify resource ownership in `-core` services.

## 4. [Pending] Mutable state in singleton service beans
- **Severity:** High | **Confidence:** High
- **Targets:** `src/main/java/com/example/JOBSHOP/JOBSHOP/Application/service/applicationServiceImpl.java:32-42`
- **Issue:** Singleton `@Service` stores per-request `remainedSkills` and `remainedQualifications` in public instance fields.
- **Recommendation:** Remove all mutable instance fields and return local DTOs per invocation.

## 5. [Resolved] Python ML artifacts embedded inside Java source tree
- **Severity:** High | **Confidence:** High
- **Targets:** Legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/service/{modelTrainAndResponse.py,modelFinal.py,RandomClassifier.py,output.csv,output2.csv,jobs.csv,*.joblib}` -> extracted to [`ai-service/`](../../ai-service/.docs/README.md).
- **Resolution:** Completed in Phase 1: all Python ML scripts, datasets, and serialized binaries were extracted into standalone `ai-service/` with in-memory model caching, hybrid TF-IDF + Random Forest + coverage ranking, `openapi.yaml`, `Dockerfile`, and `7/7` passing `pytest` tests; all 9 legacy ML files were deleted from `src/main/java/.../Employer/service/`. (Java-side HTTP adapter + MQ sync remain scheduled for Phase 5 under `G-07`.)

## 6. [Pending] `ddl-auto=update` and mixed Thymeleaf/REST controllers
- **Severity:** Medium | **Confidence:** High
- **Targets:** `src/main/resources/application.properties:10`, legacy `@Controller` classes
- **Issue:** `ddl-auto=update` causes schema drift alongside legacy MVC controllers.
- **Recommendation:** Use `jobshop/_liquibase/db.changelog-master.xml` (`ddl-auto=validate`) and retire legacy Thymeleaf MVC controllers.

## 7. [Pending] Synchronous blocking mail and ML calls in request threads
- **Severity:** Medium | **Confidence:** High
- **Targets:** `jobSeekerService.java:993-1035`, `postCotroller.java:226-232`, `jobSeekerRestController.java:234-239`
- **Issue:** Blocking SMTP calls and `new RestTemplate()` per request inside HTTP threads.
- **Recommendation:** Decouple email and AI post-sync via `lib/mq` (`@ImportArtemisMQAdapter`, `MQClientService`) after transaction commit, and use a configured HTTP client with timeouts and fallback.

## 8. [Resolved] Java 25 / Spring Boot 4.2 vs. local JDK 17 / Boot 3.x baseline
- **Severity:** High | **Confidence:** High
- **Targets:** `D:\Projects\common lib\pom.xml:12,29-37` (`java.version=25`, `spring.boot.version=4.2.0`) vs. `D:\BOB Projects\Graduation Project\pom.xml:15` (`3.4.5`, `17`).
- **Resolution:** Option A approved and applied in Phase 0: `lib/` and root reactor standardized on **Java 17 + Spring Boot 3.4.5 + Jackson 2** (`39/39` modules green, `37/37` unit tests passing).

## 9. [Pending] `common lib` Liquibase and pagination caveats to resolve during `lib/` port
- **Severity:** Medium | **Confidence:** High
- **Targets:**
  - `D:\Projects\common lib\.algoora\kodra\concerns\liquibase.md` (#1 `catalog`, #2 master ordering, #7 reserved `user` table)
  - `D:\Projects\comments\platform\.docs\README.md:175` (`PaginationInfo.noPagination()` 25-row cap)
- **Issue:** `common lib` and PIMS documented three subtle pitfalls to fix cleanly when embedding `lib/` into Job Shop: (1) avoid mapping `SyncedUser` to SQL reserved table name `user` — map to `usr_user`; (2) never hardcode `@Table(catalog = ...)`; (3) verify `PaginationInfo.noPagination()` does not silently truncate lookups at 25 rows.
- **Recommendation:** Map `SyncedUser` in `lib/user-adapter` to `usr_user`, enforce schema-agnostic `@Table`, and add unit tests in `lib/sql-db-adapter` ensuring unpaged lookups return full result sets.
