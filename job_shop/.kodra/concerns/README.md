# Frontend Review Concerns Register (`job_shop/.kodra/concerns/`)

Tracks every architectural, contract, security, and UX defect uncovered during the legacy `job_shop/` audit against the backend OpenAPI v1 specifications.

| ID | Category | Summary | Status | Target Phase |
|---|---|---|---|---|
| `FE-01` | Security / Auth | `src/config/api.js` caches `jwt` once at module load; reads `data.jwt` instead of `AuthResponseVTO.token`; no `401` expiry redirect | `[Resolved]` | Phase 1 |
| `FE-02` | Packaging / Hygiene | Package named `job_shop`; Node server deps (`express`, `cors`, `cloudinary`, browserify polyfills) & duplicate `<html>` in `public/index.html` | `[Resolved]` | Phase 1 |
| `FE-03` | Contract Mismatch | Legacy endpoints (`/auth/*`, `/api/company/*`, `/api/Post/*`, `/api/jobSeekers/*`) do not match `/api/v1/**` OpenAPI specs | `[Resolved]` | Phase 1–3 |
| `FE-04` | Error Handling | Raw `console.log` / `error.message` hides backend `ErrorVTO` (`code`, `messageEn`, `reqBodyErrors`) | `[Resolved]` | Phase 1 |
| `FE-05` | File Security | Legacy `UploadToCloudnary..js` uploads publicly to hardcoded Cloudinary cloud instead of JWT-authenticated `platform/file` (`/api/v1/files/domains/{domainId}/upload`) | `[Resolved]` | Phase 1–3 |
| `FE-06` | Routing & RBAC | No `ProtectedRoute` guards by `role`/`scopes`; missing `/verify-email` flow and Employer/Admin workspaces | `[Resolved]` | Phase 1–2 |
| `FE-07` | Governance UI | Missing `ROLE_ADMIN` Catalog CRUD UI (`skills`, `qualifications`, `fields`, `job-templates`) and AI Retrain trigger | `[Resolved]` | Phase 2 |
| `FE-08` | Core Workflows | Missing Application eligibility pre-check (`>=50%`), CV snapshot selection & FID downloads, and AI Hybrid Recommendations UI | `[Resolved]` | Phase 3 |
| `FE-09` | Notifications / UX | Missing In-App Notification Inbox & unread badge (`/api/v1/notifications/**`), accessible controls, and automated tests | `[Resolved]` | Phase 3 |

Details live in [Frontend Audit & Security Concerns](./frontend-audit-and-security-concerns.md).
