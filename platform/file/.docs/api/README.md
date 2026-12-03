# File Management API Endpoints

Generated via OpenAPI 3.0 contracts under `platform/file/_swagger/` (`file-common.yaml`, `file-file.yaml`, `file-file-version.yaml`):

| Method | Path | Security Scope | Description |
|---|---|---|---|
| `POST` | `/api/v1/files/domains/{domainId}/upload` | `290001` (`SC_UPLOAD_FILE`) | Upload multipart file to domain (`2101`, `2301`, `2403`, `2501`, `2601`, `2901`); returns 15-digit `fid`. |
| `GET` | `/api/v1/files/{fid}/download` | `290003` (`SC_DOWNLOAD_FILE`) | Download latest version (`15-digit fid`) or specific version (`18-digit fid`). |
| `GET` | `/api/v1/files/{fid}` | `290002` (`SC_READ_FILE`) | Fetch `FileVTO` metadata for latest or specific version. |
| `DELETE` | `/api/v1/files/{fid}` | `290004` (`SC_DELETE_FILE`) | Delete all versions (`15-digit`) or a single version (`18-digit`) and recalculate `lastVersion`. |
| `POST` | `/api/v1/files/{fid}/versions/upload` | `290006` (`SC_UPLOAD_FILE_VERSION`) | Upload next incremental version; returns 18-digit `fid`. |
| `GET` | `/api/v1/files/{fid}/versions` | `290005` (`SC_READ_ALL_FILE_VERSIONS`) | List all versions for a 15-digit `fid` ordered chronologically. |
