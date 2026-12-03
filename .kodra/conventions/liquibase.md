# Liquibase conventions

Adopted from `D:\Projects\common lib\.algoora\kodra\conventions\liquibase.md` and `concerns/liquibase.md`. Replaces `spring.jpa.hibernate.ddl-auto=update`.

## 1. Layout

```
lib/<library>/_liquibase/changes/
└── cs-<yyyy-MM-dd>-<n>.xml          library schema/data changesets (`service-context`, `id-counter`; NO master here)

platform/<module>/_liquibase/changes/
├── cs-<yyyy-MM-dd>-<n>.xml          module-owned DDL & seed data
└── user/cs-<yyyy-MM-dd>-<n>.xml     module scopes (`usr_scope`) & role grants (`usr_role_scope`)

jobshop/_liquibase/
├── db.changelog-master.xml          single master ordering lib/ + platform/ changesets
├── config/liquibase-{local,dev,test}.properties
└── pom.xml
```

## 2. File & Changeset Rules

- **No master in `lib/` or `platform/`:** Only `jobshop/_liquibase/` (and isolated test services) own a `db.changelog-master.xml`.
- **Naming:** `cs-<yyyy-MM-dd>-<n>.xml` (`id="1"`, `id="2"`, ..., `author="firstname.lastname"`).
- **Separate schema and data files:** Schema changes (`createTable`, `addForeignKeyConstraint`, `createIndex`) go in one file; seed `<insert>` rows go in a separate file included after schema files.
- **One schema change per changeset:** Isolate every DDL statement; never edit an already-applied changeset.
- **Typed inserts:** Always use `valueNumeric`, `valueBoolean`, `valueDate`, or `valueComputed="CURRENT_TIMESTAMP"` — never insert `0` into `AUTO_INCREMENT`.
- **MySQL column edits:** Drop FKs -> `modifyDataType` -> restate `addNotNullConstraint` -> re-add FKs in 4 separate changesets.
- **Portability (`common lib` Liquibase Concern #4):** Never use raw `<sql>` or MySQL-specific `ENUM`; verify changesets against MySQL 8 (and H2 MySQL mode if used in tests).

## 3. Master Inclusion Order (Fixes `common lib` Liquibase Concern #2)

1. `lib/service-context/_liquibase/changes/` (`sc_domain`, `sc_event`)
2. `platform/user/_liquibase/changes/` (`usr_user`, `usr_role`, `usr_scope`, `usr_role_scope`, ...)
3. `lib/id-counter/_liquibase/changes/` *(if enabled)*
4. `platform/{catalog,company,job-seeker,post,application,matching,notification}/_liquibase/changes/` (schema files, then data + `sc_domain`/`sc_event`/`usr_scope` seed files)

## Recipe

1. Add schema and data files under `<module>/_liquibase/changes/cs-<yyyy-MM-dd>-<n>.xml`.
2. Register them in dependency order inside `jobshop/_liquibase/db.changelog-master.xml`.
3. Run `mvn -pl jobshop/_liquibase -Pliquibase liquibase:update` on a throwaway MySQL database and confirm `ddl-auto=validate` succeeds.
