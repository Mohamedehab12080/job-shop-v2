# API & OpenAPI (Swagger) Integration Conventions

All REST endpoints consumed by `job_shop_front_end` are governed strictly by the backend OpenAPI 3.0 YAML specifications under `../platform/*/_swagger/*.yaml`.

## 1. Base URL & Dynamic Headers (`src/api/client.js`)

- Base URL: `process.env.REACT_APP_API_BASE_URL || "http://localhost:8089"`.
- **Dynamic Request Interceptor:** Always reads the current JWT from storage per request (`Authorization: Bearer <token>`) and sets `Accept-Language` (`localStorage.getItem("lang") || "EN"`). Never freeze `Authorization` at module import time.
- **Global Auth Expiry Interceptor:** On HTTP `401` (outside `/api/v1/auth/signin` / signup endpoints), clear stale session state, dispatch `LOGOUT`, and redirect cleanly to `/signin`.

## 2. Error Normalization (`ErrorVTO`)

Backend REST controllers return `ErrorVTO`:

```json
{
  "code": "APPLICATION-0002",
  "messageEn": "Compatibility ratio 33% is below the required 50% threshold",
  "messageAr": "...",
  "reqBodyErrors": [{ "field": "experience", "message": "must be >= 0" }]
}
```

Use `normalizeApiError(error)` from `src/api/errorNormalizer.js` everywhere so UI components receive `{ status, code, message, fieldErrors }`.

## 3. Contract Discipline by Module

| API File | Backend Spec Folder | Base Path Prefix |
|---|---|---|
| `authApi.js` | `platform/user/_swagger/user-auth.yaml` | `/api/v1/auth/**` |
| `userApi.js` | `platform/user/_swagger/user-{user,location}.yaml` | `/api/v1/users/**`, `/api/v1/locations/**` |
| `catalogApi.js` | `platform/catalog/_swagger/catalog-*.yaml` | `/api/v1/catalog/**` |
| `companyApi.js` | `platform/company/_swagger/company-*.yaml` | `/api/v1/companies/**`, `/api/v1/company-fields/**`, `/api/v1/employers/**` |
| `jobSeekerApi.js` | `platform/job-seeker/_swagger/job-seeker-*.yaml` | `/api/v1/job-seekers/**` |
| `postApi.js` | `platform/post/_swagger/post-management.yaml` | `/api/v1/posts/**`, `/api/v1/companies/*/posts`, `/api/v1/employers/*/posts` |
| `applicationApi.js` | `platform/application/_swagger/application-endpoints.yaml` | `/api/v1/posts/*/applications*`, `/api/v1/job-seekers/me/applications`, `/api/v1/applications/**` |
| `matchingApi.js` | `platform/matching/_swagger/matching-endpoints.yaml` | `/api/v1/matching/**` |
| `notificationApi.js` | `platform/notification/_swagger/notification-inbox.yaml` | `/api/v1/notifications/**` |
| `fileApi.js` | `platform/file/_swagger/file-*.yaml` | `/api/v1/files/**` |
