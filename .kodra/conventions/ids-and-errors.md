# IDs and error codes

Aligned with `D:\Projects\common lib\.algoora\kodra\conventions\id-prefixes.md` and `D:\Projects\comments\.algoora\kodra\conventions\ids-and-errors.md`. Numeric IDs for domains, events, scopes, and lookups are partitioned cleanly so `lib/` IDs and `platform/` IDs never collide in `sc_domain`, `sc_event`, or `usr_scope`.

## 1. Reserved `lib/` Prefixes (`10`–`20`)

| Prefix | `lib/` Module | Domains / IDs |
|---|---|---|
| `10` | `security` | `JWT_TOKEN(1001)`, `INTERNAL_REQUEST(1002)` |
| `11` | *(reserved — workflow-engine)* | — |
| `12` | `sql-db-adapter` | `QUERY_BUILDER(1201)`, `DB_CONFIG(1202)`, `ENTITY_INSTANCE(1203)` |
| `13` | `id-counter` | `COUNTER(1301)` |
| `14` | `common` | `COMMON(1401)` |
| `18` | `ai-adapter` | `AI(1801)` |
| `19` | `service-context` | `DOMAIN(1901)`, `EVENT(1902)` |
| `20` | `rest` | `REST(2001)` |

## 2. Job Shop Platform Module Prefixes (`21`–`28`)

Because `lib/rest` owns prefix `20`, Job Shop business modules start at **`21`**:

| Module | Prefix (`PP`) | Table Prefix |
|---|---|---|
| `user` | `21` | `usr_` |
| `catalog` | `22` | `cat_` |
| `company` | `23` | `cmp_` |
| `job-seeker` | `24` | `js_` |
| `post` | `25` | `pst_` |
| `application` | `26` | `app_` |
| `matching` | `27` | `mch_` |
| `notification` | `28` | `ntf_` |

*(Next free prefix: `29`.)*

## 3. Numeric ID Scheme

| Artifact | Format | Example | Defined In |
|---|---|---|---|
| Domain | `PP` + `DD` | `2501` (`POST`), `2601` (`APPLICATION`) | `<Module>Domains` enum, `sc_domain` |
| Event | `PPDD` + `EE` | `260101` (`APPLICATION_SUBMITTED`) | `<Module>Events` enum, `sc_event` |
| API Scope | `PP` + `00` + `NN` (or `PPNNNN`) | `250001` (`CREATE_POST`) | `SecurityAPIScopes.SC_*`, `usr_scope` |
| Error Code | `NNNN` per domain | `"0001"` (`POST-0001`, `APPLICATION-0002`) | `<Module>Errors` enum |

## 4. Domains, Events, and Errors in Java (`lib/common` Interfaces)

```java
@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationDomains implements Domains {
    APPLICATION(2601, "jobshop.platform.application.application");

    private final Integer id;
    private final String destination;
}

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationEvents implements Events {
    APPLICATION_SUBMITTED(260101, ApplicationDomains.APPLICATION),
    APPLICATION_DECIDED(260102, ApplicationDomains.APPLICATION);

    private final Integer id;
    private final Domains domain;
}

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationErrors implements Errors {
    APPLICATION_NOT_FOUND(APPLICATION, "0001", "Application {0} not found", "الطلب غير موجود {0}"),
    ELIGIBILITY_THRESHOLD_NOT_MET(APPLICATION, "0002", "Match ratio {0}% is below 50%", "نسبة التطابق أقل من 50%");

    private final Domains domain;
    private final String code;
    private final String messageEn;
    private final String messageAr;
}
```

- `Errors.getFullCode()` produces `<DOMAIN>-<code>` (e.g., `APPLICATION-0002`), returned inside `lib/common`'s `ErrorVTO` by `lib/rest`'s `RESTGlobalExceptionHandler` / `lib/security`'s `SecurityErrorResponses`.
- Every `Events` constant has a matching `sc_event` row inserted via Liquibase; `sc_domain` and `sc_event` tables come from `lib/service-context/_liquibase/changes/`.

## Recipe

1. Never use prefixes `10`–`20` for business modules (reserved for `lib/`).
2. Add new `Domains`, `Events`, and `Errors` enums implementing `lib/common` interfaces using `@Getter @Accessors(fluent = true)`.
3. Insert matching `sc_domain`, `sc_event`, and `usr_scope` rows in `<module>/_liquibase/changes/`.
