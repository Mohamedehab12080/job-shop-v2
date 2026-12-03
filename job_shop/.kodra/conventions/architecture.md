# Frontend Architecture Conventions

`job_shop_front_end` follows a strict four-layer React SPA architecture inside `job_shop/src/`:

1. **Transport & Contract Layer (`src/api/`):**
   - Owns the single shared Axios instance (`src/api/client.js`) and domain API modules (`authApi.js`, `userApi.js`, `catalogApi.js`, `companyApi.js`, `jobSeekerApi.js`, `postApi.js`, `applicationApi.js`, `matchingApi.js`, `notificationApi.js`, `fileApi.js`).
   - Every function maps 1:1 to a backend OpenAPI operation in `../platform/*/_swagger/*.yaml` and unwraps `response.data`.
   - Never import `axios` directly inside React components or Redux reducers.

2. **State & Side-Effect Layer (`src/store/`):**
   - Domain-organized Redux thunks and reducers (`auth`, `user`, `catalog`, `company`, `employer`, `jobSeeker`, `post`, `application`, `matching`, `notification`, `file`).
   - Standardizes loading flags, pagination metadata (`page`, `size`, `totalElements`), and normalized `ErrorVTO` objects (`code`, `message`, `fieldErrors`).

3. **Application Contexts, Theme & Routing (`src/context/`, `src/theme/`, `src/components/routing/`):**
   - `ThemeContext` synchronizes MUI `ThemeProvider` palette (`light` / `dark`) and `document.documentElement.classList` (`dark`).
   - `ToastContext` provides uniform user feedback for async mutations without `window.alert()`.
   - `ProtectedRoute` enforces authentication, `role`, and `scopes` before rendering protected layouts.

4. **Presentation Layer (`src/components/`, `src/pages/`):**
   - Reusable accessible primitives (`PageHeader`, `StatusBadge`, `SkillChipList`, `EmptyState`, `ConfirmDialog`, `PaginationBar`).
   - Feature views grouped cleanly by bounded context (`auth`, `layout`, `feed`, `posts`, `matching`, `applications`, `jobSeeker`, `company`, `employer`, `catalog`, `notifications`, `profile`).
   - Dead CRA tutorial files (`Public.js`, `AppContent.js`, `WelcomeContent.js`, `axios_helper.js`), typoed paths (`UploadToCloudnary..js`, `CotactsModal.jsx`, `recommededPost/`), and server-side Node/Express/Cloudinary packages are banned.
