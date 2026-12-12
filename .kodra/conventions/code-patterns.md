# Code patterns

How Java code in every Job Shop business module is structured, combining layered Clean Architecture boundaries with the in-repo `lib/` abstractions (`common`, `logger`, `sql-db-adapter`, `user-adapter`, `security`, `rest`).

## 1. Where each class goes

| Class / Artifact | Module / Package (`com.jobshop.platform.<module>.`) |
|---|---|
| Entity `<X>` | `<module>-model` / `model.entity` |
| Hand-written DTO, event data, filter | `<module>-model` / `model.{dto,event.data,filter}` |
| Enums (`<Module>Domains`, `<Module>Events`, `<Module>Errors`, statuses) | `<module>-model` / `model.enums` |
| `<Module>Variables`, `Abstract<Module>Config` | `<module>-model` / `model.config` |
| Generated OpenAPI DTO / VTO / ResultSet | `<module>-model` / `model.generated` (never edited) |
| `<X>Service`, `<X>Repository`, `<Module>ProxyService` | `<module>-api` / `api.{service,repository}`, `proxy.service` |
| `<X>RepositoryImpl`, `<X>JPARepository`, `<X>QueryBuilder` | `<module>-repository` / `repository.{impl,jpa,query}` |
| `<X>ServiceImpl`, `<X>Mapper` (MapStruct) | `<module>-core` / `core.{service,mapper}` |
| `<X>ControllerImpl`, `SecurityAPIScopes` | `<module>-core` / `controller`, `controller.config` |
| Generated `<X>Controller` interface | `<module>-core` / `controller.generated` (never edited) |
| MQ / domain event listener | `<module>-core` / `core.listener` (or `mq.handler`) |
| `Import<Module>Core`, `Import<Module>Repository` | `annotation.imports` |

## 2. Module wiring

- `<Module>Variables` holds `MODULE_LABEL`, `MODULE_PATH = "jobshop.platform.<module>"`, and bean/topic constants.
- `@Import<Module>Core` imports `@Import<Module>Repository` and scans leaf packages (`core.service`, `core.mapper`, `controller`, `core.listener`).
- Constructor injection only (`private final` fields + Lombok `@RequiredArgsConstructor`; `lombok.config` copies `@Qualifier`). Never use field `@Autowired`.
- Never keep mutable request-scoped fields on `@Service` / `@Component` singletons.

## 3. Controller

Controllers implement the OpenAPI-generated `<X>Controller` interface, secure via `@Secured`, and delegate immediately:

```java
@RestController
@RequiredArgsConstructor
public class PostControllerImpl implements PostsController {
    private final PostService postService;

    @Override
    @Secured({SecurityAPIScopes.SC_CREATE_POST})
    public ResponseEntity<NewRecordVTO> _createPost(PostDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(dto));
    }
}
```

- All controller handler methods are `public` (never `private`).
- No repository access, no mapping, and no business rules inside controllers.

## 4. Service

- Annotated with `@Service`, `@LogClass` (`lib/logger`), and `@RequiredArgsConstructor`.
- `@Transactional` on every write method; `@Transactional(readOnly = true)` on reads.
- Validate existence & ownership via `get<Entity>Validated(Long id)` declared in `-api`.
- Throw `new BusinessException(<Module>Errors.X, args...)` (`lib/common`); never return `null` or `HTTP 200` with `state=false`.
- Publish cross-module events via `lib/mq` (`MQClientService`) or `@TransactionalEventListener(AFTER_COMMIT)`.

## 5. Repository & Query Builder (`lib/sql-db-adapter`)

- `<X>RepositoryImpl` wraps `<X>JPARepository` and `<X>QueryBuilder extends AbstractQueryBuilderV2<X, XSearchFilter>`.
- **Zero redundant derived JPA methods:** `<X>JPARepository extends JpaRepository<X, ID>` should NOT declare Spring Data finder/exists/count methods (`findBy...`, `existsBy...`, `countBy...`) when they can be expressed via `<X>SearchFilter` + `<X>QueryBuilder` (`selectAllByFilters` / `countAllByFilters` with `PaginationInfo.builder().pageSize(1).build()` or `PaginationInfo.noPagination()`). Reserve `*JPARepository` methods strictly for bulk JPQL `@Modifying` updates or multi-table projections.
- Standard repository methods: `insert`, `update`, `delete`, `selectById` (`Optional<X>`), `selectAllByFilters`, `countAllByFilters`.
- `<X>QueryBuilder` delegates common filters to `super.addTitleFilters`, `super.addCreationFilters`, `super.addModificationFilters`, `super.addActivationFilters`, `super.addSoftDeletionFilters` and **exclusively** uses Hibernate JPA Static Metamodel `path(...)` expressions (`path(Entity_.FIELD)` / `path(Entity_.RELATION, RelatedEntity_.ID)`) — never hardcoded `"item.<field>"` string literals (see [`embeddables-and-filters.md`](embeddables-and-filters.md)).

## 6. Entity (`lib/sql-db-adapter` + `lib/user-adapter`)

- Embed `CreationAudit` (`creation`), `ModificationAudit` (`lastModification`), `Activation` (`activation`), `SoftDeletion` (`softDeletion`), and `Title`/`Description` where applicable.
- Implement `CreationAudited` / `ModificationAudited` so `lib/sql-db-adapter`'s `AuditEventListener` populates audit fields automatically via `SyncedUserAdapterService.getCurrentUserId()` (no `@EntityListeners` on entities).
- Store enums with `@Enumerated(EnumType.STRING)` (never ordinal ints or MySQL `ENUM`).

## 7. Mapper (MapStruct) & Tests (`lib/unit-test`)

- Abstract `@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, injectionStrategy = InjectionStrategy.CONSTRUCTOR)` classes.
- Unit tests use `lib/unit-test` (JUnit + Mockito + Spring Test) and isolated slice/app tests may use `@ImportUserAdapterMock` + `@ImportSecurityAdapterMock`.

## Recipe

1. Schema: `cs-YYYY-MM-DD-N.xml` in `<module>/_liquibase/changes/`.
2. Spec: `<module>/_swagger/<module>-<tag>.yaml` referencing `lib/common` & `lib/user-adapter` schemas; regenerate.
3. Model: entity with `lib/` embeddables, `<X>SearchFilter`, `<Module>Domains`/`Events`/`Errors`.
4. Api & Repository: interfaces in `-api`; `Impl` + `JPARepository` + `AbstractQueryBuilderV2` in `-repository`.
5. Core: MapStruct mapper, `@LogClass` service throwing `BusinessException`, `@Secured` controller.
6. Scopes & Tests: `usr_scope` changeset + `SecurityAPIScopes` + unit tests.
