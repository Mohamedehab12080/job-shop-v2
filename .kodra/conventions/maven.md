# Maven conventions

## 1. GroupIds & ArtifactIds

| Scope | `groupId` | `artifactId` Example |
|---|---|---|
| Root reactor | `com.jobshop` | `jobshop-backend` |
| Shared Library BOM | `com.jobshop.lib` | `lib-bom` |
| Shared Library modules (`lib/<name>/*`) | `com.jobshop.lib.<name>` | `common-model`, `security-adapter-core`, `sql-db-adapter-model` |
| Platform BOM | `com.jobshop.platform` | `platform-bom` |
| Business module layers (`platform/<module>/*`) | `com.jobshop.platform.<module>` | `<module>-model`, `<module>-api`, `<module>-repository`, `<module>-core` |
| Module adapters | `com.jobshop.platform.<module>.adapter` | `ai-matching-adapter` |
| Deployable app & Liquibase | `com.jobshop.app` | `jobshop-app`, `jobshop-liquibase` |

## 2. BOM & Version Management (`lib-bom` + `platform-bom`)

- **No separate Nexus repo required:** `lib/lib-bom` and `platform/platform-bom` live in the same reactor and are built together by `mvn -am`.
- No module POM declares dependency `<version>` directly; versions are managed by `lib-bom` (`${jobshop.lib-bom.version}`) and `platform-bom` (`${jobshop.platform-bom.version}`).
- `lib/*` modules import **only** `lib-bom` (never `platform-bom`).
- `platform/*` modules import `lib-bom` and `platform-bom`.
- `jobshop-app` imports `lib-bom` and `platform-bom`, and brings runtime implementations of all `lib/*-core` and `platform/*-core` modules.
- **Add dependencies only to the consuming module POM**, never globally in the root POM.

## 3. Layer Dependency Scopes

- Between `platform/<module>` modules and `lib/` APIs/models: declare `<scope>provided</scope>` in `platform/*` so `jobshop-app` supplies the single runtime implementation cleanly:
  ```xml
  <dependency>
      <groupId>com.jobshop.lib.common</groupId>
      <artifactId>common-api</artifactId>
      <scope>provided</scope>
  </dependency>
  ```
- `<module>-api` brings `<module>-model` with default `compile` scope.
- Tests use `com.jobshop.lib:unit-test` (`<scope>test</scope>`) plus `user-adapter-mock` / `security-adapter-mock` where isolated module integration tests need auth/user context.

## 4. Build Profiles & Commands

| Profile | Purpose |
|---|---|
| `default` (`!skipDefaultModules`) | Builds `lib-bom`, `platform-bom`, all `lib/*`, all `platform/*`, and `jobshop-app` in layer order (BOM -> Model -> API -> Core -> Repository -> Proxy -> Mocks -> App) |
| `service-swagger-models`, `service-swagger-controllers` | OpenAPI model/controller generation + formatter/impsort |
| `liquibase` | Executes `liquibase:update` on `jobshop/_liquibase/db.changelog-master.xml` |

```bash
# Full clean build
mvn clean install -DskipTests

# Fast incremental build of one module + its in-repo lib/ and platform/ dependencies
mvn -o -B -pl platform/post/post-core -am test-compile

# Run unit tests for a module
mvn -B -pl platform/matching/matching-core -am test
```

## Recipe

1. Add new `lib/` modules to `lib/lib-bom/pom.xml`; add new `platform/` modules to `platform/platform-bom/pom.xml`.
2. Add module paths to root `pom.xml` in layer order under the `default` profile.
3. Verify no circular dependencies with `mvn validate`.
