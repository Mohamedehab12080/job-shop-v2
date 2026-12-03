# Events & asynchronous integration conventions

Implements Thesis §7.3 (*Event-Driven Asynchronous Architecture & MLOps*) using in-repo `lib/service-context` (`sc_domain`, `sc_event`) and `lib/mq` (`@ImportArtemisMQAdapter`, `MQClientService`, `MQListenerService`, `MQRequestContextService`).

## 1. Core Domain Events (`sc_domain` & `sc_event`)

| Event | ID (`PPDDEE`) | Domain (`PPDD`) | Destination (`Domain.destination()`) | Consumed By |
|---|---|---|---|---|
| `USER_REGISTERED` | `210101` | `USER` (`2101`) | `jobshop.platform.user.user` | `notification-core` (verification email) |
| `PASSWORD_RESET_REQUESTED` | `210201` | `AUTH` (`2102`) | `jobshop.platform.user.auth` | `notification-core` (1h reset link email) |
| `POST_PUBLISHED` | `250101` | `POST` (`2501`) | `jobshop.platform.post.post` | `matching/adapter/ai-matching-adapter` (sync live post to `ai-service`) |
| `POST_DELETED` | `250102` | `POST` (`2501`) | `jobshop.platform.post.post` | `matching/adapter/ai-matching-adapter` (remove post from `ai-service`) |
| `APPLICATION_SUBMITTED` | `260101` | `APPLICATION` (`2601`) | `jobshop.platform.application.application` | `notification-core` (notify employer + inbox) |
| `APPLICATION_DECIDED` | `260102` | `APPLICATION` (`2601`) | `jobshop.platform.application.application` | `notification-core` (notify job seeker + inbox) |

## 2. `lib/mq` & `lib/service-context` Rules

- Every `Events` enum constant must have a matching `sc_event` row in Liquibase (after `lib/service-context/_liquibase/changes/`).
- Publish via `MQClientService` **only after database commit** (`@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)`), passing `event.domain().id()` in `DOMAIN_ID` MQ headers.
- Consumers implement `MQEventListenerHandler` / `@JmsListener` with `MQRequestContextService` (propagating `USER_ID`, `USERNAME` cleanly while `lib/logger` masks any token values), idempotency checks, and Artemis DLQ configuration.

## Recipe

1. Declare `<Module>Domains` and `<Module>Events` (`21`–`28`) in `<module>-model`.
2. Add `sc_domain` / `sc_event` Liquibase inserts in `<module>/_liquibase/changes/`.
3. Define immutable `<EventName>EventData` in `<module>-model/model/event/data`.
4. Publish post-commit via `MQClientService` and consume via `MQEventListenerHandler` in `notification-core` / `ai-matching-adapter`.
