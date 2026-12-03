# Catalog module — Dependencies

| Type | Artifact (`com.jobshop.lib.*`) | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}` | `Domains`, `Events`, `Errors`, `BusinessException`, `Lookup*` |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}` | `Title`, `Activation`, `SoftDeletion`, `AbstractQueryBuilderV2`, `SearchFilter` |
| In-repo `lib/` | `user-adapter-{model,api}` | `CreationAudit`, `ModificationAudit` |
| In-repo `lib/` | `logger-adapter-api`, `rest-adapter-api`, `unit-test` | `@LogClass`, REST error contracts, unit testing |
| In-repo (legacy coupling) | `company` (`companyField`, `companyFieldJob`) | `jobModelRestController.findAllAndCheckForEachCompany` queries company context directly |
