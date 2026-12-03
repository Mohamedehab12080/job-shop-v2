# Notification module (`28`)

Asynchronous email and in-app notifications for account verification, 1-hour password reset links, new matched applications (to Employers), and application accept/reject decisions (to Job Seekers) — Thesis FR-09 & §7.3.

- **Module Prefix:** `28` | **Target Table Prefix:** `ntf_`
- **Legacy Sources:** `Registration/event/registrationCompleteEvent.java`, `Registration/event/listener/registrationCompleteEventListener.java`, `Registration/config/mailSenderConfig.java`, and inline mail calls in `postCotroller` & `jobSeekerRestController`

## Contents

- [APIs](api/README.md): Target notification inbox endpoints (FR-09).
- [Database](database/notification-sql-structure.md): Target `ntf_` schema and ERD.
- [Domains & Errors](domain/README.md): `NOTIFICATION` (`2801`) and consumed domain events.
- [Sequence Diagrams](sequence-diagram/README.md): Async Artemis consumer idempotency & inbox read/ownership flows.
- [Dependencies](notification-dependencies.md): In-repo `lib/mq`, mail & module dependencies.
- [Configurations](notification-configs.md): Externalized SMTP & broker settings.
- [Review](review/README.md): 3 open concerns (`2 High`, `1 Medium`, `0 Low`).
- [History](notification-history.json): Scan log.
