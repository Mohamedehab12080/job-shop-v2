# File Management Review Findings & Security Hardening

All PIMS `platform/file` architectural review findings proactively resolved during Job Shop port:

| # | Finding | Resolution in Job Shop `platform/file` |
|---|---|---|
| 01 | Download endpoint lacked `@Secured` | Added `@Secured({SecurityAPIScopes.SC_DOWNLOAD_FILE, INTERNAL_SERVICE})` (`290003`) on `_downloadFile` and verified `401` in `FileModuleIntegrationTest`. |
| 08 | Version delete left `lastVersion` stale | `deleteByFid` queries remaining versions sorted by `version DESC` to recalculate `lastVersion` or removes the parent `FlFile` when empty. |
| 09 | New version kept first version extension | `FileVersionServiceImpl` updates `FlFile.extension` and uses the uploaded file's sanitized extension for `serverFileName`. |
| 10 | Daily counter date rollover | `DailyCounterServiceImpl.getNewCount()` is `synchronized`, checks `activeDate.isBefore(LocalDate.now())`, and resets safely before `MAX_DAILY_COUNT = 99_999`. |
| 11–12 | Path traversal & raw `Content-Disposition` filenames | `StorageServiceImpl.sanitizeFilename` strips directory separators and control characters; `assertWithinRoot` rejects normalized paths outside `rootBaseUrl`; `ContentDisposition.attachment().filename(..., UTF_8)` prevents header injection; `Files.deleteIfExists` makes delete idempotent. |
| 14 | Proxy missing read/download methods | `FileMgtProxyService` exposes `uploadFile`, `downloadFile`, `getFileByFID`, `updateFileUsage`, and `deleteAllByFids` across both `LocalFileProxyService` (`@Primary`) and `RestClientFileProxyService`. |
| 15 | Missing Arabic error messages & HTTP status codes | `FileErrors` includes `httpStatusCode` + bilingual EN/AR messages for all error codes `FILE_0001`–`0012`. |
| 19 | Missing automated tests | Added `StorageAndFilenameUnitTest` (`2` unit tests) and `FileModuleIntegrationTest` (`H2 + Liquibase ddl-auto=validate + MockMvc`) covering upload, security, extension rejection, versioning, proxy linking, QueryBuilders, and delete. |
