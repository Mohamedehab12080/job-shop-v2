# Swagger (OpenAPI 3.0) conventions

Adopted from `D:\Projects\common lib\pom.xml` (`service-swagger-models`, `service-swagger-controllers`) and `D:\Projects\comments\.algoora\kodra\conventions\swagger.md`.

## 1. Where Specs Live

| Owner | Spec Folder |
|---|---|
| Shared `lib/` schemas | `lib/common/_swagger/common.yaml`, `lib/user-adapter/_swagger/user-adapter.yaml`, `lib/sql-db-adapter/_swagger/sql-db-adapter.yaml` |
| Platform module | `platform/<module>/_swagger/` (`<module>-common.yaml` + one `<module>-<tag>.yaml` per tag) |
| Python ML service | `ai-service/openapi.yaml` |

## 2. Shared `lib/` Schema `<importMappings>`

Module specs `$ref` shared `lib/` schemas instead of redefining them, and `openapi-generator-maven-plugin` maps them via `<importMappings>` (matching `common lib/pom.xml`):
- `TitleTO` -> `com.jobshop.lib.common.model.generated.TitleTO`
- `DescriptionTO` -> `com.jobshop.lib.common.model.generated.DescriptionTO`
- `LookupDTO` / `LookupVTO` / `LightLookupVTO` / `LookupResultSet` / `NewRecordVTO` -> `com.jobshop.lib.common.model.generated.*`
- `ErrorVTO` -> `com.jobshop.lib.common.model.vto.ErrorVTO`
- `CreationVTO` / `ModificationVTO` / `LightUserVTO` / `Genders` -> `com.jobshop.lib.user.adapter.model.generated.*`
- `OrderDirections` -> `com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections`

## 3. Clean RESTful API & Generation Rules

- Base path: `/api/v1/<plural-resource>` (and `/api/v1/auth/*` for public auth).
- Never edit generated files (`**/model/generated/**`, `**/controller/generated/**`); `_merged_spec.yaml` is git-ignored.
- Run `service-swagger-models` and `service-swagger-controllers` profiles to regenerate models (`<module>-model`) and controller interfaces (`<module>-core`).
- Interactive Swagger UI (`/swagger-ui.html`) is served by `jobshop-app` via `springdoc-openapi`.
- Update [`job_shop/.docs/api-migration-map.md`](../../job_shop/.docs/api-migration-map.md) on every contract change.

## Recipe

1. Author `<module>-<tag>.yaml` referencing `lib/common` & `lib/user-adapter` schemas.
2. Regenerate models/interfaces via Maven Swagger profiles.
3. Implement `<X>ControllerImpl` delegating to `<X>Service` and verify `/v3/api-docs`.
