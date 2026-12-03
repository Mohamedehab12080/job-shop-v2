# JobShop Frontend Modernization Plan (`job_shop_front_end`)

Phased modernization roadmap aligning `job_shop/` 1:1 with the 9 backend OpenAPI v1 modules (`platform/*/_swagger/*.yaml`) and the Python Hybrid AI service. Each phase ships on its own branch & Pull Request.

---

### Phase 1 — Governance, Package Rename & Core Foundation (`ehab-frontend-phase1-kodra-and-foundation`) `[Done]`
1. Establish `job_shop/.kodra/` (`conventions/`, `concerns/`, `plans/`) and update `job_shop/.docs/`.
2. Rename npm package from `job_shop` -> `job_shop_front_end` in `package.json`, `package-lock.json`, `public/manifest.json`, `public/index.html` (removing duplicate HTML), and strip unused Node/Cloudinary dependencies.
3. Build core `src/api/` REST client (`client.js` with dynamic JWT interceptor + `401` expiry handler + `errorNormalizer.js`) and all 10 OpenAPI-aligned endpoint modules (`authApi`, `userApi`, `catalogApi`, `companyApi`, `jobSeekerApi`, `postApi`, `applicationApi`, `matchingApi`, `notificationApi`, `fileApi`).
4. Build `src/utils/rbac.js`, `src/utils/fileHelpers.js`, `src/theme/theme.js`, `src/context/{ThemeContext,ToastContext}.jsx`, common UI primitives (`src/components/common/*`), `ProtectedRoute`, and modernized `store/` session & notification slices + initial Jest tests.
- **Gate:** `npm test -- --watchAll=false` + `npm run build` pass with exit code `0`.

### Phase 2 — Auth Flows, App Shell, User Social, Admin Catalog & Company/Employer Workspace (`ehab-frontend-phase2-auth-company-catalog`) `[Planned]`
1. Implement public Auth pages: `/signin`, `/signup` (Seeker & Company with `/api/v1/locations/values`), `/verify-email`, `/request-reset`, `/reset-password/:token`.
2. Build responsive `AppLayout` (Sidebar rail, Sticky TopBar with Global Search, Notification Bell unread badge, Theme toggle, Role pill, Profile menu) + Right Discovery Rail (`FollowSuggestions`, user search).
3. Build `/profile` & `/users/:userId` (Avatar upload `domainId=2101` via `AuthenticatedFileImage`, Contacts editor, Followers/Followings tabs, Follow toggle).
4. Build `/admin/catalog` (`ROLE_ADMIN`: Skills, Qualifications, Fields, Job Templates creation & search + `POST /api/v1/matching/ai/retrain`).
5. Build `/company/dashboard` & `/companies/:companyId` (`ROLE_COMPANY_ADMIN`: Company profile & logo upload `domainId=2301`, Company Fields CRUD + Job Templates, Employer provisioning & field assignment) and `/employer/workspace` (`ROLE_EMPLOYER` profile & assigned fields).
- **Gate:** Component & RBAC tests pass + `npm run build` succeeds.

### Phase 3 — Job Seeker Inventory & CVs, 3NF Posts, Hybrid AI Matching, Applications & Notifications (`ehab-frontend-phase3-seeker-posts-matching-apps`) `[Planned]`
1. Build `/seeker/profile` & `/job-seekers/:jobSeekerId`: Seeker profile editor, Skills & Qualifications degree manager (`PUT /api/v1/job-seekers/me/skills-qualifications`), and disk-backed CV Manager (`domainId=2403` upload -> `/api/v1/job-seekers/me/cvs`, download/delete).
2. Build Job Feed & Search (`/`, `/posts/search`, `/posts/:postId`) supporting `GET /api/v1/matching/feed` (Compatibility Ratio badge + matched/missing skills) & `POST /api/v1/posts/search`, plus Company/Employer Post Composer & Editor (template prefill + banner upload `domainId=2501`).
3. Build Eligibility-Gated Apply Drawer (`GET /api/v1/posts/{postId}/applications/eligibility`), My Applications Tracker (`/applications`, withdraw & CV snapshot download), and Employer Ranked Applicant Review (`/posts/:postId/applicants`, accept/reject & snapshot download).
4. Build AI Career Recommendation Studio (`/recommendations`) and Full Notification Inbox (`/notifications`), remove all remaining legacy dead files, finalize `job_shop/.docs/frontend-final-review.md`, and run complete regression verification.
- **Gate:** Full unit + integration Jest suite & production build green.
