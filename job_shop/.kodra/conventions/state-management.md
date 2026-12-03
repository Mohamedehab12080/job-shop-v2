# State Management & Session Conventions

1. **Auth Session Shape (`AuthResponseVTO` + `UserProfileVTO`):**
   - `signin`, `signupJobSeeker`, and `signupCompany` return `{ token, userId, email, userName, role, scopes, status, message }`.
   - Persist `token` and decoded session metadata (`userId`, `role`, `scopes`) cleanly; clear all storage keys on `logout` (`localStorage.removeItem("jwt")`, `"session"`).
   - Never assume `role === "ADMIN"` blindly; always treat roles (`ROLE_ADMIN`, `ADMIN`, `ROLE_COMPANY_ADMIN`, `COMPANY`, `ROLE_EMPLOYER`, `EMPLOYER`, `ROLE_JOB_SEEKER`, `JOB_SEEKER`) through `normalizeRole()` in `src/utils/rbac.js`.

2. **Immutable Updates & Request Feedback:**
   - Every thunk returns a resolved `{ ok: true, data }` or `{ ok: false, error }` envelope so form modals (`Formik`, drawers, confirm dialogs) can display inline server errors (`reqBodyErrors`) and close deterministically on success.
   - Reducers never mutate existing state arrays or objects (`push`/`splice`). Use immutable spread/map/filter transforms.
   - Store paginated collections with `{ content, totalElements, page, size, loading, error }` matching `PostSearchPageVTO`, `ApplicationPageVTO`, and `MatchingFeedPageVTO`.
