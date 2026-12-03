# Repository layout

## 1. Top level

```
jobshop-root/
├── pom.xml                          root reactor `com.jobshop:jobshop-backend`: plugin management, profiles, module list (lib + platform + jobshop)
├── lombok.config                    copies `@Qualifier` onto generated constructors
├── CLAUDE.md                        AI assistant guide and prefix index
├── README.md                        project overview and architecture summary
├── lib/                             in-repo shared infrastructure libraries (from `common lib`, no separate Nexus repo)
│   ├── lib-bom/                     BOM managing every `lib/` artifact
│   ├── common/                      Domains, Events, Errors, BusinessException, ErrorVTO, TitleTO/DescriptionTO
│   ├── logger/                      @LogClass, @LogFunction, InputOutputLogAspect (JWT token masking)
│   ├── json/                        JSON adapter utilities
│   ├── session/                     ThreadLocal RequestContext + SLF4J MDC
│   ├── rest/                        RESTGlobalExceptionHandler, RESTWebConfig, InitRequestContextRESTFilter
│   ├── security/                    JWTService, AuthenticationRESTFilter, SecurityErrorResponses + _test/security-adapter-mock
│   ├── sql-db-adapter/              AbstractQueryBuilderV2, SearchFilter, embeddables, AuditEventListener + sql-db-adapter-test
│   ├── user-adapter/                SyncedUser, CreationAudit, ModificationAudit, CreationVTO/ModificationVTO + _test/user-adapter-mock
│   ├── service-context/             SCDomain, SCEvent, sc_domain/sc_event Liquibase & repositories
│   ├── mq/                          ActiveMQ Artemis MQClientService, MQListenerService, MQRequestContextService
│   ├── proxy-adapter/               ModuleProxyService (LOCAL / REST)
│   ├── ai-adapter/                  AIAdapterConfig, AIDomains, AIErrors
│   ├── id-counter/                  (optional) ctr_* encoded ID counter
│   └── swagger/, unit-test/         shared OpenAPI spec helpers & unified test starter
├── platform/
│   ├── platform-bom/                BOM of all platform modules and adapters
│   ├── .docs/                       master index of all module docs & review concerns
│   └── <module>/                    one folder per business domain (user, catalog, company, job-seeker, post, application, matching, notification)
├── jobshop/                         deployable modular monolith & runtime packaging
│   ├── jobshop-app/                 Spring Boot executable application: main class, `@Import*` wiring
│   ├── _liquibase/                  master changelog `db.changelog-master.xml` including `lib/` and `platform/` changesets
│   └── config/<profile>/            externalized runtime properties (`local`, `dev`, `test`)
├── ai-service/                      standalone Python 3.12 ML microservice (Flask/FastAPI, NLTK, TF-IDF, Random Forest, Cosine Sim)
│   └── .docs/                       AI microservice documentation
├── job_shop/                        React.js + Redux Thunk SPA frontend
│   └── .docs/                       frontend-to-backend API migration map
├── docker/                          `docker-compose.yml` (MySQL 8, ActiveMQ Artemis, ai-service, jobshop-app)
└── .kodra/
    ├── conventions/                 engineering conventions
    ├── plans/                       phased refactoring and feature plans
    └── concerns/                    cross-cutting architectural & security concerns
```

## 2. A business module — `platform/<module>`

```
platform/<module>/
├── <module>-model/                  entities, enums (Domains, Events, Errors), DTOs/VTOs/ListItems/ResultSets, SearchFilters, <Module>Variables
├── <module>-api/                    service, repository, and proxy interfaces
├── <module>-repository/             `<X>RepositoryImpl`, `<X>JPARepository`, `<X>QueryBuilder` (`AbstractQueryBuilderV2`), `Import<Module>Repository`
├── <module>-core/                   `<X>ServiceImpl`, MapStruct `<X>Mapper`, `<X>ControllerImpl`, `SecurityAPIScopes`, listeners, `Import<Module>Core`
├── <module>-proxy/                  optional `LOCAL` / `REST` proxy flavours (`ModuleProxyService`)
├── adapter/<adapter-name>/          external/async adapters (e.g., `matching/adapter/ai-matching-adapter`)
├── _swagger/                        OpenAPI 3.0 YAML specs, one file per tag (`<module>-<tag>.yaml` + `<module>-common.yaml`)
├── _liquibase/changes/              Liquibase `cs-YYYY-MM-DD-N.xml` changesets (and `changes/<target>/` for cross-module seed data)
└── .docs/                           module documentation and `review/` concerns (see `module-docs.md`)
```

Rules:
- Business modules depend on `lib/` `-api`/`-model` artifacts (`<scope>provided</scope>`) and other platform modules' `-api` (or `ModuleProxyService`), never `-core` or `-repository`.
- `jobshop-app` hosts no business logic; it declares runtime dependencies on all `lib/*-core` and `platform/*-core` artifacts and applies their `@Import*` annotations.
- No Python scripts, CSV datasets, or `.pkl`/`.joblib` binaries live inside `lib/` or `platform/`.

## 3. Java packages

| Scope | Package Root |
|---|---|
| In-repo `lib/` modules | `com.jobshop.lib.<module>.*` (or adapted `algoora.lib.*` during migration; `adapter` never a package segment in new libs) |
| Platform business modules | `com.jobshop.platform.<module>.{model,api,repository,core,annotation}` |
| Deployable `jobshop-app` | `com.jobshop.app.*` |

## Recipe

1. Keep `lib/` infrastructure generic and free of Job Shop business rules.
2. Put every domain's code inside `platform/<module>/{model,api,repository,core}`.
3. Register new `lib/` and `platform/` modules in their respective BOMs (`lib-bom`, `platform-bom`), root `pom.xml`, `jobshop-app`, and `jobshop/_liquibase/db.changelog-master.xml`.
