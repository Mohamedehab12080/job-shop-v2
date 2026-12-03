# Frontend Phase 1 — OpenAPI v1 Core Foundation, RBAC & Contract Governance (`job_shop_front_end`)

After freezing our modular Java/Spring Boot backend OpenAPI v1 contracts, rebuilding the frontend required more than UI polish — it started by eliminating static token headers, public third-party upload workarounds, server-side Node bloat, and unnormalized HTTP errors.

In **Frontend Phase 1**, we established standalone frontend governance ([`job_shop/.kodra/`](../../.kodra/conventions/README.md)), renamed the package to **`job_shop_front_end`**, stripped unused server dependencies (`express`, `cors`, `cloudinary`, browserify polyfills), and built a clean four-layer React SPA foundation aligned 1:1 with all 9 backend Swagger modules.

---

## Architecture Diagram — Contract-First SPA Transport & Guard Layer

```mermaid
flowchart LR
    UI["React Components &amp; Pages"] --> STORE["Redux Store + Thunks<br/>(auth, notifications)"]
    STORE --> APIS["10 OpenAPI v1 Clients<br/>(src/api/*Api.js)"]
    APIS --> CLIENT["Axios apiClient (src/api/client.js)<br/>• Dynamic JWT Bearer Interceptor<br/>• Accept-Language (EN / AR)<br/>• Global 401 Expiry Logout"]
    CLIENT --> ERR["normalizeApiError (ErrorVTO)<br/>{ status, code, message, fieldErrors }"]
    UI --> GUARD["ProtectedRoute + rbac.js<br/>(ROLE_ADMIN, COMPANY_ADMIN, EMPLOYER, JOB_SEEKER)"]
```

---

## What Changed & Why It Matters

1. **Dynamic Request/Response Interceptors (`src/api/client.js`):**
   Legacy Axios instances captured `localStorage.getItem("jwt")` once at import time, breaking newly authenticated sessions until a hard browser refresh. Our interceptor injects live credentials on every request, maps `AuthResponseVTO.token` + `role` + `scopes`, and handles `401` expiration automatically.
2. **Uniform `ErrorVTO` Normalization (`src/api/errorNormalizer.js`):**
   Converts backend `{ code, messageEn, messageAr, reqBodyErrors }` payloads into localized user alerts (`ToastContext`) and per-field Formik error maps.
3. **Domain-Aware File Pre-Validation (`src/utils/fileHelpers.js`):**
   Replaces legacy Cloudinary utilities with `platform/file` domain bounds (`2101` user avatars, `2301` company media, `2403` CVs, `2501` post banners) and `AuthenticatedFileImage` Blob rendering.
4. **Foundational UI Primitives & Tests (`src/components/common/*`):**
   Standardized `StatusBadge`, `SkillChipList`, `EmptyState`, `ConfirmDialog`, `PageHeader`, `ProtectedRoute`, light/dark MUI + Tailwind theme tokens, and Jest unit tests covering `errorNormalizer`, `rbac`, `fileHelpers`, and route guards.

---

## Ready-to-Post LinkedIn Copy

> **Frontend Modernization — Phase 1: Contract-First Architecture & Security Foundations**
>
> A clean backend deserves a disciplined frontend. In Phase 1 of modernizing `job_shop_front_end` (React 18 + MUI v5 + Tailwind CSS), we focused strictly on architectural foundations before touching a single feature page:
>
> 🔹 **100% OpenAPI v1 Alignment:** Replaced brittle hardcoded paths with 10 modular API clients generated around our Swagger specs (`/api/v1/auth`, `users`, `catalog`, `companies`, `job-seekers`, `posts`, `applications`, `matching`, `notifications`, `files`).
> 🔹 **Dynamic Session & `ErrorVTO` Interceptors:** Eliminated stale import-time JWT headers, added `Accept-Language` (`EN`/`AR`) negotiation, automatic `401` expiration logout, and localized field-level validation normalization.
> 🔹 **RBAC & Secure File Primitives:** Introduced role/scope guards (`ROLE_ADMIN`, `ROLE_COMPANY_ADMIN`, `ROLE_EMPLOYER`, `ROLE_JOB_SEEKER`) and domain-validated authenticated file Blob rendering replacing anonymous cloud uploads.
>
> Clean separation between transport, state, routing, and presentation pays off in every screen that follows.
>
> `#ReactJS #SoftwareArchitecture #OpenAPI #FrontendEngineering #CleanCode #RBAC #GraduationProject`
