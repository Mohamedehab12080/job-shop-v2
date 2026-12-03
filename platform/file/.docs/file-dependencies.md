# File Management Module Dependencies

- **Upstream `lib/` dependencies:** `common-model`, `common-api`, `sql-db-adapter-model`, `sql-db-adapter-api`, `user-adapter-model`, `user-adapter-api`, `service-context-model`, `service-context-api`, `proxy-adapter-model`, `proxy-adapter-api`, `logger-adapter-api`, `session-manager-api`, `mq-adapter-api`, `rest-adapter-model`, `security-adapter-api`, `swagger`.
- **Downstream consumers:**
  - `platform/job-seeker` (`file-api` / `FileMgtProxyService`) — domain `2403` (`cvs/`).
  - `platform/application` (`file-api` / `FileMgtProxyService`) — domain `2601` (`applications/`).
  - `platform/post` (`file-api` / `FileMgtProxyService`) — optional domain `2501` banner FID linking.
