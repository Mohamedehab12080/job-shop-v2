# Frontend Audit & Security Concerns (`FE-01`–`FE-09`)

Detailed evidence from auditing `job_shop/src/**` against `../platform/*/_swagger/*.yaml`.

## `FE-01` — Static JWT Header & Wrong Token Field (`[Resolved]` -> Phase 1)
- **Legacy Evidence:** `src/config/api.js` evaluates `Authorization: Bearer ${localStorage.getItem("jwt")}` once on initial import, so subsequent signins omit the header. `src/store/Auth/Action.js` checks `data.jwt`, whereas `AuthResponseVTO` returns `token`, `userId`, `role`, `scopes`.
- **Resolution:** Replace with Axios request interceptor reading live storage, persist full session (`token`, `userId`, `userName`, `email`, `role`, `scopes`), and add `401` response interceptor.

## `FE-02` — Package Name, Bloated Server Dependencies & Corrupted `index.html` (`[Resolved]` in `package.json`, `public/index.html`)
- **Legacy Evidence:** `package.json` used `"name": "job_shop"` and included server/polyfill packages (`express`, `cors`, `cloudinary`, `browserify-*`, `@cloudinary/*`) alongside CRA 5 (`webpack` conflict) and duplicate nested `<!DOCTYPE html>` blocks inside `public/index.html`.
- **Resolution:** Renamed package to `job_shop_front_end`, stripped unused backend/polyfill dependencies in `package.json`, cleaned `public/index.html` + `public/manifest.json`, and scheduled removal of dead tutorial files (`Public.js`, `WelcomeContent.js`, `AppContent.js`, `axios_helper.js`, `Application.jsx`, `UploadToCloudnary..js`).

## `FE-03` — OpenAPI `/api/v1/**` Contract Divergence (`[Resolved]` -> Phase 1–3)
- **Legacy Evidence:** Thunks hit removed endpoints (`/auth/sendMail`, `/api/jobSeekers/findProfile`, `/api/company/findComapnyFields/{id}`, `/api/Post/postSearch`, etc.).
- **Resolution:** Implement modular `src/api/*Api.js` strictly aligned with all 9 backend `_swagger/*.yaml` modules and map thunks/UI to those DTOs/VTOs.

## `FE-04` — Unhandled `ErrorVTO` & Field Validation Feedback (`[Resolved]` -> Phase 1)
- **Legacy Evidence:** Actions swallow errors or store `error.message`; Formik modals close or fail silently.
- **Resolution:** Implement `normalizeApiError()` in `src/api/errorNormalizer.js` plus `ToastContext` and uniform thunk `{ ok, data, error }` results.

## `FE-05` — Unauthenticated Cloudinary Upload vs `platform/file` (`[Resolved]` -> Phase 1–3)
- **Legacy Evidence:** `UploadToCloudnary..js` posts anonymously to Cloudinary and stores external URLs.
- **Resolution:** Use `fileApi` against `POST /api/v1/files/domains/{domainId}/upload` (`2101`, `2301`, `2403`, `2501`), authenticated Blob image rendering (`AuthenticatedFileImage`), and authenticated CV/snapshot downloads.

## `FE-06` — Missing RBAC Route Guards & Email Verification (`[Resolved]` -> Phase 1–2)
- **Legacy Evidence:** `App.js` only checks `auth.user ? <Home /> : <Authentication />` without role-aware routes or `/verify-email`.
- **Resolution:** Add `ProtectedRoute` checking `normalizeRole()` / `hasScope()`, plus `/verify-email`, `/request-reset`, `/reset-password/:token`, and dedicated Admin/Company/Employer/Seeker routes.

## `FE-07` — Missing Admin Catalog & AI Retrain UI (`[Resolved]` -> Phase 2)
- **Legacy Evidence:** Frontend only fetched skills/qualifications/fields/job templates read-only; no `ROLE_ADMIN` creation or `POST /api/v1/matching/ai/retrain` UI.
- **Resolution:** Add `/admin/catalog` workspace with tabbed CRUD + search for Skills, Qualifications, Fields, Job Templates, and AI Retrain trigger.

## `FE-08` — Missing Eligibility Pre-Check, 3NF Posts & Hybrid AI Studio (`[Resolved]` -> Phase 3)
- **Legacy Evidence:** Legacy `ApplyModal` sends unvalidated applies without checking `ApplicationEligibilityVTO`; `RecommendationPath` lacked RF career prediction breakdown and threshold controls.
- **Resolution:** Integrate `GET /api/v1/posts/{postId}/applications/eligibility`, CV selection, Employer ranked applicants with accept/reject + CV download, and AI Recommendation Studio (`recommendedPosts`, `recommendedCareers`, `rfPredictedTitles`, `fallbackUsed`).

## `FE-09` — Missing Notification Inbox & Accessible Component Tests (`[Resolved]` -> Phase 3)
- **Legacy Evidence:** No UI existed for `platform/notification` (`/api/v1/notifications/**`), and `App.test.js` only had the broken CRA `"learn react"` stub.
- **Resolution:** Build top-bar notification bell badge + `/notifications` inbox page, modernize all interactive accessibility (`button` / `IconButton` / `aria-label`), and add Jest + React Testing Library test coverage.
