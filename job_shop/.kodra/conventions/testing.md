# Frontend Testing & Verification Conventions

1. **Runner:** Jest + React Testing Library (`npm test -- --watchAll=false`).
2. **Minimum Required Test Coverage:**
   - **Unit Tests:**
     - `errorNormalizer`: Backend `ErrorVTO` extraction, `reqBodyErrors` field map, fallback network error messages.
     - `rbac`: `normalizeRole()`, `hasRole()`, `hasScope()`, role default home path mapping.
     - `fileHelpers`: Domain size/extension validation (`2101`, `2301`, `2403`, `2501`) and `isFileFid()` detection.
   - **Integration / Component Tests (with MemoryRouter + Redux Store + mocked APIs):**
     - `ProtectedRoute` redirecting unauthenticated users to `/signin` and unauthorized roles to `/unauthorized` or role home.
     - Authentication flows (`SigninForm`, `SignupForm`, `VerifyEmailPage`, `ResetPasswordPage`) dispatching normalized payloads and displaying `ErrorVTO` messages.
     - Job Seeker eligibility-gated `ApplyPanel` (disabling submit when `eligible === false` / `< 50%` and rendering `remainedSkills` / `remainedQualifications`).
     - Notification Bell + Inbox marking unread notifications read and updating unread count.
3. **Zero-Warning Build Gate:** Every branch/PR must pass both `npm test -- --watchAll=false` and `npm run build` with exit code `0`.
