# Job Shop backend conventions

Engineering conventions adapted from PIMS (`D:\Projects\comments\.algoora\kodra`) and the shared library (`D:\Projects\common lib\.algoora\kodra`), aligned with the Job Shop Graduation Project Thesis (`Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf`). New modules, in-repo `lib/` packages, and refactored code follow these rules; gaps in the current legacy code are recorded in [`platform/<module>/.docs/review/`](../../platform/.docs/README.md) and [`.kodra/concerns/`](../concerns/README.md).

## Conventions

| Document | Covers |
|---|---|
| [Repository layout](repository-layout.md) | `lib/`, `platform/`, `jobshop/`, `ai-service/`, `docker/`, Java packages |
| [Library structure](library-structure.md) | In-repo `lib/` modules (`common`, `security`, `rest`, `sql-db-adapter`, `user-adapter`, `mq`, `service-context`, `ai-adapter`, mocks) |
| [Maven](maven.md) | `groupId`s, `artifactId`s, `lib-bom` + `platform-bom`, dependency scopes, build profiles |
| [Code patterns](code-patterns.md) | Controller, service, repository, query builder, entity, MapStruct mapper, JUnit tests |
| [Embeddables & filters](embeddables-and-filters.md) | `Title`, `Description`, `Activation`, `SoftDeletion`, `CreationAudit`, `ModificationAudit`, `AbstractQueryBuilderV2` |
| [IDs and error codes](ids-and-errors.md) | Reserved `lib/` prefixes (`10`–`20`), platform prefixes (`21`–`28`), `Domains`, `Events`, `Errors`, `BusinessException` |
| [Database](database.md) | `jobshop` schema, table prefixes (`sc_`, `usr_`, `cat_`, `cmp_`, `js_`, `pst_`, `app_`, `mch_`, `ntf_`), 3NF |
| [Liquibase](liquibase.md) | `cs-YYYY-MM-DD-N.xml` changesets in `lib/` and `platform/`, master changelog in `jobshop/_liquibase` |
| [Swagger](swagger.md) | OpenAPI 3.0 per-tag YAML specs (`_swagger/`), `openapi-generator` `importMappings`, springdoc UI |
| [Security scopes](security-scopes.md) | `lib/security` JWT claims, `RoleHierarchy`, `SecurityAPIScopes`, `security-adapter-mock`, ownership |
| [Configuration](configuration.md) | `jobshop/config/<profile>/` layout, property prefixes, externalized secrets |
| [Events & async](event-sourcing.md) | `lib/service-context` + `lib/mq` (Artemis), domain events for notifications & AI corpus sync |
| [Module documentation](module-docs.md) | `.docs/` folder structure, naming rules, diagrams, and review concerns |

## Plans & Concerns

- Active target refactoring plan: [`plans/01-pims-architecture-refactor.md`](../plans/01-pims-architecture-refactor.md)
- Cross-cutting architectural, JDK/Boot compatibility, and security concerns: [`concerns/README.md`](../concerns/README.md)
