# Plan 01 — Refactor Job Shop to PIMS + In-Repo `lib/` Architecture

**Goal:** Transform the legacy monolithic Spring Boot codebase under `src/main/java/com/example/JOBSHOP/JOBSHOP/` into a clean PIMS-grade modular monolith built on an **in-repo `lib/` suite** (modeled on `D:\Projects\common lib`), `platform/<module>/{model,api,repository,core}`, `jobshop/jobshop-app`, standalone `ai-service/`, Liquibase migrations, OpenAPI 3.0 contracts, MapStruct, ActiveMQ Artemis events, and updated `job_shop/` React Redux calls — grounded in [Job_Shop_Graduation_Project_Thesis_EELU.pdf](../../Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf).

**Status:** `[In Progress — Phase 4 Complete (job-seeker & post Modules Implemented; Phases 0–3 Enhanced)]`

---

## 0. Architectural Decision: In-Repo `lib/` & JDK / Boot Baseline

1. **In-Repo `lib/` (No External Nexus):**
   - Core modules from `D:\Projects\common lib` live inside `lib/` (`lib-bom`, `common`, `logger`, `json`, `session`, `rest`, `security`, `sql-db-adapter`, `user-adapter`, `service-context`, `mq`, `proxy-adapter`, `ai-adapter`, `swagger`, `unit-test`, plus `_test/user-adapter-mock` and `_test/security-adapter-mock`).
   - Excluded Algoora DevOps-specific tools (`vcs-adapter`, `vcs-host-adapter`, `task-tracker-adapter`, `doc-generator-adapter`, `barcode-adapter`); `id-counter` remains optional.
   - Prefixes `10`–`20` reserved for `lib/`; prefixes `21`–`29` assigned to Job Shop's 9 `platform/` modules (`user` `21`, `catalog` `22`, `company` `23`, `job-seeker` `24`, `post` `25`, `application` `26`, `matching` `27`, `notification` `28`, `file` `29`).
2. **Selected Toolchain Baseline — Option A (`Java 17 + Spring Boot 3.4.5 + Jackson 2`):**
   - Approved by developer on 2026-12-03 to match local JDK 17 (`17.0.12`) while preserving all `lib/` features (`ThreadLocal` + SLF4J `MDC`, JWT `<hidden>` log masking, `SecurityErrorResponses` `401 JWT_TOKEN-0005` / `403 JWT_TOKEN-0006` + filter-chain CORS, `RESTGlobalExceptionHandler`, `AbstractQueryBuilderV2`, `usr_user` mapping).

---

## 1. Legacy-to-Target Package & `lib/` Mapping

| Legacy Package (`com.example.JOBSHOP.JOBSHOP.*`) | Target Module / `lib/` Equivalent | `lib/` Dependencies Used |
|---|---|---|
| `Base/*`, `response/*`, `Validators/*`, `config/{auditorAwareImpl,JacksonConfig,LocalDateTimeSerializer}` | Replaced by **`lib/common`**, **`lib/sql-db-adapter`**, **`lib/user-adapter`**, **`lib/rest`**, **`lib/logger`**, **`lib/session`** | `BusinessException`, `Domains`/`Events`/`Errors`, `ErrorVTO`, `Title`/`Description`/`Activation`/`SoftDeletion`, `CreationAudit`/`ModificationAudit`, `AuditEventListener`, `AbstractQueryBuilderV2`, `RESTGlobalExceptionHandler`, `@LogClass`, `RequestContext` |
| `Registration/*` (excl. mail), `User/*`, `location/*` | **`platform/user`** (Prefix `21`, `usr_`) | `common`, `security`, `rest`, `session`, `logger`, `sql-db-adapter`, `user-adapter`, `service-context` |
| `skills/*`, `degrees/*`, `fields/*`, `courses/*` | **`platform/catalog`** (Prefix `22`, `cat_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `rest` |
| `companyAdministrator/*`, `Employer/*` (Java classes only) | **`platform/company`** (Prefix `23`, `cmp_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `rest`, `user-api`, `catalog-api` |
| `jobSeeker/*` (profile, skills, qualifications, CV) | **`platform/job-seeker`** (Prefix `24`, `js_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `rest`, `user-api`, `catalog-api` |
| `Post/*` (posts, postField, search specs) | **`platform/post`** (Prefix `25`, `pst_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `rest`, `mq`, `service-context`, `company-api`, `catalog-api` |
| `Application/*` + `/apply`, accept/reject/best-apps | **`platform/application`** (Prefix `26`, `app_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `rest`, `mq`, `service-context`, `post-api`, `job-seeker-api`, `matching-api` |
| `jobSeekerService` matching/Flask + `postCotroller` recommendation/feed | **`platform/matching`** (Prefix `27`, `mch_`) + `adapter/ai-matching-adapter` | `common`, `ai-adapter`, `rest`, `logger`, `mq`, `post-api`, `job-seeker-api` |
| `Registration/event/*`, `Registration/config/mailSenderConfig.java`, inline emails | **`platform/notification`** (Prefix `28`, `ntf_`) | `common`, `sql-db-adapter`, `user-adapter`, `logger`, `mq` (`@ImportArtemisMQAdapter`), `service-context` |
| `JobshopApplication.java`, `config/{corsConfig,webConfig,startUp}`, `userRegistrationSecurityConfig` | **`jobshop/jobshop-app`** + `jobshop/_liquibase` + `jobshop/config/<profile>` | Imports all `@Import*` annotations from `lib/` and `platform/`, hosts `db.changelog-master.xml` |
| `Employer/service/{modelTrainAndResponse.py,modelFinal.py,RandomClassifier.py,*.csv,*.joblib}` | **`ai-service/`** | Standalone Python 3.12 Flask/FastAPI service |
| `templates/*.html`, `allTests/testController.java`, `ImageReader.java`, legacy MVC controllers | **Retired** | Replaced by `job_shop/` SPA, Springdoc UI, and `lib/unit-test` |

---

## 2. Target Maven & Repository Structure

```
jobshop-root/
├── pom.xml (reactor: lib-bom + lib/* + platform-bom + platform/* + jobshop-app)
├── lombok.config
├── lib/
│   ├── lib-bom/
│   ├── {common,logger,json,session,rest,security,sql-db-adapter,user-adapter,service-context,mq,proxy-adapter,ai-adapter,swagger,unit-test}/
│   ├── user-adapter/_test/user-adapter-mock
│   └── security/_test/security-adapter-mock
├── platform/
│   ├── platform-bom/
│   ├── user/{user-model,user-api,user-repository,user-core,_swagger,_liquibase,.docs}
│   ├── catalog/{catalog-model,catalog-api,catalog-repository,catalog-core,_swagger,_liquibase,.docs}
│   ├── company/{company-model,company-api,company-repository,company-core,_swagger,_liquibase,.docs}
│   ├── job-seeker/{job-seeker-model,job-seeker-api,job-seeker-repository,job-seeker-core,_swagger,_liquibase,.docs}
│   ├── post/{post-model,post-api,post-repository,post-core,_swagger,_liquibase,.docs}
│   ├── application/{application-model,application-api,application-repository,application-core,_swagger,_liquibase,.docs}
│   ├── matching/{matching-model,matching-api,matching-repository,matching-core,adapter/ai-matching-adapter,_swagger,_liquibase,.docs}
│   └── notification/{notification-model,notification-api,notification-repository,notification-core,_swagger,_liquibase,.docs}
├── jobshop/
│   ├── jobshop-app/
│   ├── _liquibase/db.changelog-master.xml
│   └── config/{local,dev,test}/
├── ai-service/
├── docker/docker-compose.yml
└── job_shop/
```

---

## 3. Phased Execution Plan

### Phase 0 — Reactor, In-Repo `lib/`, BOMs & Infra `[Done]`
1. Created root reactor `pom.xml` (legacy backed up to `pom.legacy.xml`), `lombok.config`, `lib/lib-bom`, and `platform/platform-bom`.
2. Ported and adapted the 14 `lib/` modules from `D:\Projects\common lib` under `lib/` for Java 17 + Spring Boot 3.4.5 + Jackson 2 (`37/37` unit tests passing).
3. Created `docker/docker-compose.yml` (MySQL 8.4 + ActiveMQ Artemis), `.env.example`, `jobshop/config/{local,dev,test}/`, and `jobshop/_liquibase/db.changelog-master.xml` starting with `lib/service-context/_liquibase/changes/`.
- **Gate:** `mvn test` passes across all 39 reactor modules (`37/37` unit tests) and Liquibase baseline verified.

### Phase 1 — Extract `ai-service/` (Python ML Microservice) `[Done]`
1. Extracted Python scripts and datasets out of `src/main/java/.../Employer/service/` into standalone `ai-service/` (`app.py`, `config.py`, `ml/{preprocessing,schemas,trainer,matcher}.py`, `datasets/`, `tests/`, `requirements.txt`, `Dockerfile`, `openapi.yaml`) and removed legacy `.py`/`.csv`/`.joblib` files from Java sources.
2. Implemented thread-safe in-memory `EngineState` cache (`TF-IDF (1,2)`-gram matrix, `RandomForestClassifier`, `LabelEncoder`, token sets) with atomic swap on `POST /train-model` and live upsert/delete on `/corpus/posts`, fixing legacy `cleanup()` tech-symbol stripping (`C#`, `.NET`, `C++`, `Node.js`) and unused-classifier comma-split scoring via weighted Hybrid Ranking + Top-3 Role Prediction.
3. Added `/health`, `/v1/recommendations`, `/corpus/posts` (`POST` & `DELETE /{postId}`), `openapi.yaml`, `Dockerfile`, and `docker/docker-compose.yml` service entry.
- **Gate:** `pytest -v` passes **`7/7`** tests across preprocessing, training (`97.67%` accuracy, `98.84%` top-3 accuracy, `97.99%` macro F1), hybrid ranking, live corpus mutation, and REST endpoints.

### Phase 2 — `user` (`21`) & `notification` (`28`) Modules `[Done]`
1. Implemented `platform/user/{user-model,user-api,user-repository,user-core}` and `platform/user/_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`usr_role`, `usr_scope`, `usr_role_scope`, `usr_user`, `usr_user_contact`, `usr_follow`, `usr_location`, `usr_verification_token`, `usr_password_reset_token` + `sc_domain`/`sc_event`/`usr_scope` seeds), exposing `/api/v1/auth/**`, `/api/v1/users/**`, and `/api/v1/locations/**` via OpenAPI-generated controller interfaces (`_swagger/*.yaml` + `generate.bat`).
2. Wired `lib/security` (`JWTServiceImpl` + `AuthenticationRESTFilter` + `RoleHierarchy`: `ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER` + HTTP status support on `lib/common` `Errors` & `lib/rest`) and `SyncedUserAdapterServiceImpl` mapping `usr_user`, fixing duplicate email (`409 USER-0002`), invalid credentials (`401 AUTH-0001`), self-follow (`400 FOLLOW-0001`), and `updateContacts` deduplication.
3. Implemented `platform/notification/{notification-model,notification-api,notification-repository,notification-core}` and `platform/notification/_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`ntf_notification`, `ntf_email_log`, scope `280001`), stateless `UserEventMQHandler` + `AMQUserEventListener` consuming `USER_REGISTERED` (`210101`) & `PASSWORD_RESET_REQUESTED` (`210201`), idempotent in-app notifications, externalized `JavaMailSender` dispatch, and OpenAPI-generated `/api/v1/notifications/**` (`NotificationController`) with ownership enforcement (`403 NOTIFICATION-0002`).
- **Gate:** Verified OpenAPI codegen (`service-user`, `service-notification`), unit tests, and full H2/Liquibase (`ddl-auto=validate`) + MockMvc integration tests across `user-core` and `notification-core`.

### Phase 3 — `catalog` (`22`) & `company` (`23`) Modules `[Done]`
1. Implemented `platform/catalog/{catalog-model,catalog-api,catalog-repository,catalog-core}`, `_swagger/*.yaml`, and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`cat_skill`, `cat_qualification`, `cat_field`, `cat_job_template`, `cat_job_template_skill`, `cat_job_template_qualification`, scopes `220001`–`220002`) with `lib/` embeddables, `AbstractQueryBuilderV2`, `@LogClass`, `@Secured`, OpenAPI-generated controllers, and `CompanyCatalogExclusionProvider` SPI.
2. Added `UserAccountService` (`user-api`/`user-core`) for cross-module user lifecycle provisioning/soft-deletion without circular module dependencies.
3. Implemented `platform/company/{company-model,company-api,company-repository,company-core}`, `_swagger/*.yaml`, and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`cmp_company_admin`, `cmp_company_profile`, `cmp_company_field`, `cmp_company_field_skill`, `cmp_company_field_qualification`, `cmp_company_field_job`, `cmp_employer`, `cmp_employer_profile`, `cmp_employer_field`, scopes `230001`–`230003`), fixing the legacy empty-stream `skillNames` drop (`CompanyReview #01`), enforcing cross-company isolation (`403 COMPANY-0003`), and verifying H2/Liquibase (`ddl-auto=validate`) + MockMvc integration tests across `catalog-core` (`4/4`), `company-core` (`4/4`), `user-core` (`5/5`), and `notification-core` (`2/2`).
- **Gate:** Verified OpenAPI codegen (`service-catalog`, `service-company`), unit tests, and full H2/Liquibase + MockMvc integration tests confirming catalog exclusion (`availableForCompany=true`), `skillNames` population, cross-company isolation (`403 COMPANY-0003`), and disabled-login blocking after employer deletion.

### Phase 4 — `job-seeker` (`24`) & `post` (`25`) Modules `[Done]`
1. Implemented `platform/job-seeker/{job-seeker-model,job-seeker-api,job-seeker-repository,job-seeker-core}`, `_swagger/*.yaml` (`JobSeekerProfileController`, `JobSeekerInventoryController`), and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`js_job_seeker`, `js_job_seeker_profile`, `js_job_seeker_skill`, `js_job_seeker_qualification`, unified `js_job_seeker_cv`, scopes `240001`–`240003`), replacing the legacy 1,596-line `jobSeekerService` god-service and duplicate CV tables.
2. Implemented `platform/post/{post-model,post-api,post-repository,post-core}`, `_swagger/*.yaml` (`PostController`), and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`pst_post`, `pst_post_field`, `pst_post_skill`, `pst_post_qualification` 3NF, events `250101` `POST_PUBLISHED` & `250102` `POST_DELETED`, scopes `250001`–`250003`), fixing the inverted `!Role.jobSeeker` check, `private` controller methods, cross-company `403 POST-0002` isolation, and `LocalDateTime.parse` bug via `PostQueryBuilder` (`AbstractQueryBuilderV2`).
3. Completed cross-phase enhancements across Phases 0–3 (`PaginationInfo.noPagination()` fix + `SortingInfo` multi-level generic resolution in `lib/sql-db-adapter`, FastAPI timing/CORS middleware in `ai-service`, `CompanyService`/`EmployerService` lookup polish, complete ERDs & sequence diagrams across all `.docs/`, and LinkedIn architecture posts in [`docs/linkedin/`](../../docs/linkedin/README.md)).
- **Gate:** Verified H2/Liquibase (`ddl-auto=validate`) + MockMvc integration & unit tests across `sql-db-adapter-core` (`2/2`), `user-core` (`5/5`), `notification-core` (`2/2`), `catalog-core` (`4/4`), `company-core` (`4/4`), `job-seeker-core` (`3/3`), `post-core` (`3/3`), and `ai-service` (`7/7` pytest).

### Phase 5 — `application` (`26`) & `matching` (`27`) Modules `[Done]`
1. Implemented `platform/matching/{matching-model,matching-api,matching-repository,adapter/ai-matching-adapter,matching-core}`, `_swagger/*.yaml` (`MatchingController`), and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`mch_match_audit`, `mch_ai_sync_outbox`, domains `2701`–`2702`, scopes `270001`–`270003`) with Thesis Eq. 3.1 deterministic ratio engine $R(u,p)$, bounded `RestClient` AI adapter extending `lib/ai-adapter` with deterministic fallback, and `PostEventMQHandler` syncing `POST_PUBLISHED` (`250101`) / `POST_DELETED` (`250102`) outbox rows.
2. Implemented `platform/application/{application-model,application-api,application-repository,application-core}`, `_swagger/*.yaml` (`ApplicationController`), and `_liquibase/changes/{cs-2026-12-03-1,cs-2026-12-03-2}.xml` (`app_application` with `uk_app_seeker_post`, `app_application_skill`, `app_application_qualification`, `app_application_cv`, domain `2601`, events `260101`–`260102`, scopes `260001`–`260002`) with stateless `ApplicationServiceImpl`, 50% eligibility gate (`422 APPLICATION-0002`), optional CV snapshot, ranked post review with post ownership enforcement (`403`), and `ApplicationEventMQHandler` + `AMQApplicationEventListener` in `notification-core`.
3. Updated `platform/matching/.docs/**`, `platform/application/.docs/**` (ERDs, sequence diagrams, `[Resolved]` review statuses), and added [`docs/linkedin/phase-5-hybrid-matching-and-application-workflow.md`](../../docs/linkedin/phase-5-hybrid-matching-and-application-workflow.md).
- **Gate:** Verified OpenAPI codegen (`service-matching`, `service-application`), unit tests, and H2/Liquibase (`ddl-auto=validate`) + MockMvc integration suites across `ai-matching-adapter`, `matching-core`, `application-core`, `notification-core`, and full platform regression suites.

### PIMS Parity — Repository QueryBuilders & `platform/file` (`29`) `[Done]`
1. Added `SearchFilter`, `selectAllByFilters`/`countAllByFilters` APIs, and `AbstractQueryBuilderV2` QueryBuilders across every repository in all existing modules (`ehab-pims-query-builders`).
2. Implemented `platform/file/{file-model,file-api,file-repository,file-proxy,file-core}`, `_swagger/*.yaml`, `_liquibase/changes/cs-2026-12-03-{1,2}.xml` (`fl_domain_config`, `fl_file`, `fl_file_version`, `fl_daily_counter`, domain `2901`, events `290101`–`290104`, scopes `290001`–`290006`) and replaced `file_data` `BLOB` storage in `job-seeker` (`js_job_seeker_cv`) and `application` (`app_application_cv`) with indexed `file_fid` references managed via `FileMgtProxyService` (`ehab-pims-file-module`).

### Phase 6 — `jobshop-app` Cutover & Legacy Cleanup `[Done]`
1. Created [`jobshop/jobshop-app`](../../jobshop/jobshop-app/pom.xml) (`JobshopApplication` + `ServiceProxyConfig`) wiring `@ImportCommon`, `@ImportLogger`, `@ImportJSONAdapter`, `@ImportRequestContext`, `@ImportRESTAdapter`, `@ImportProxyAdapter`, `@ImportSecurityAdapter`, `@ImportSQLDBAdapter`, `@ImportServiceContextRepository`, `@ImportArtemisMQAdapter`, `@ImportAIAdapter`, `@ImportFileProxy`, `@ImportAiMatchingAdapter`, `@EnableScheduling`, and all 9 `@Import<Module>Repository` + `@Import<Module>Core` platform annotations.
2. Aligned [`lib/swagger/pom.xml`](../../lib/swagger/pom.xml) to `swagger-annotations-jakarta:2.2.29` (matching `springdoc-openapi-starter-webmvc-ui:2.8.6`) so `/v3/api-docs` renders across all unified controllers without `NoSuchMethodError`.
3. Validated Liquibase master + `spring.jpa.hibernate.ddl-auto=validate` and full cross-module lifecycle in `JobshopApplicationEndToEndIntegrationTest` (Actuator health, `/v3/api-docs`, user signup/signin, catalog, company/employer, job-seeker inventory + disk CV upload/download, post, AI matching, application snapshot `2601` + ranked review + acceptance, notifications).
4. Retired legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/`, `src/main/resources/templates/*.html`, `src/main/resources/application.properties`, `src/test/java/com/example/...`, and `pom.legacy.xml`; added [`jobshop/jobshop-app/.docs/overview.md`](../../jobshop/jobshop-app/.docs/overview.md) and [`docs/linkedin/phase-6-app-cutover-and-legacy-retirement.md`](../../docs/linkedin/phase-6-app-cutover-and-legacy-retirement.md).
- **Gate:** `mvn -o test -pl jobshop/jobshop-app` (`JobshopApplicationEndToEndIntegrationTest`: 1/1 passing) + full 78-module reactor build passing with zero failures/skips.

### Phase 7 — React Frontend (`job_shop/`) API Migration & E2E Verification
1. Update `job_shop/src/store/**` to call `/api/v1/**` per [`job_shop/.docs/api-migration-map.md`](../../job_shop/.docs/api-migration-map.md).
2. Run end-to-end verification across Job Seeker, Employer, and Company Admin flows (Thesis TC-01 – TC-10).
