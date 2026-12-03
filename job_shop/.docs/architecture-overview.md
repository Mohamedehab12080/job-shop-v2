# Frontend Architecture Overview (`job_shop_front_end`)

## High-Level Layers

```mermaid
flowchart TB
    UI["Presentation Layer<br/>(src/pages &amp; src/components)"]
    CTX["Contexts, Theme &amp; Guards<br/>(ThemeContext, ToastContext, ProtectedRoute, RBAC)"]
    STORE["Redux State &amp; Async Thunks<br/>(src/store/*)"]
    API["OpenAPI v1 REST Clients<br/>(src/api/* + client.js + errorNormalizer.js)"]
    BE["JobShop Spring Boot Modular Backend<br/>(/api/v1/** on :8089) + Hybrid AI"]

    UI --> CTX
    UI --> STORE
    STORE --> API
    API -->|JWT Bearer + Accept-Language + Multipart| BE
    BE -->|VTO / PageVTO / Blob / ErrorVTO| API
```

## Module Map (`src/`)

- `src/api/`: Dynamic Axios client, `ErrorVTO` normalizer, and 10 Swagger-aligned API modules covering every backend platform controller.
- `src/utils/`: Role/scope normalization & RBAC checks (`rbac.js`), file extension/size validation (`fileHelpers.js`), formatting helpers (`formatters.js`).
- `src/theme/`: Unified MUI v5 light/dark design theme synced with Tailwind CSS dark mode.
- `src/context/`: `ThemeContext` (persisted `localStorage` mode) and `ToastContext` (accessible Snackbar alerts).
- `src/store/`: Redux store and domain slices for auth/session, user social graph, catalog, company/employers, job seeker inventory & CVs, posts, matching, applications, and notifications.
- `src/components/`: Common reusable UI primitives, routing guards, layout shell, and bounded-context pages/modals.
