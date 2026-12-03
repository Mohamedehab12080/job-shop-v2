# Frontend (`job_shop/`) to Backend REST API Migration Map

Tracks every Redux Thunk endpoint currently called by `job_shop/src/store/` and `job_shop/src/config/api.js` against its modernized `/api/v1/**` OpenAPI contract.

> **Base URL:** `job_shop/src/config/api.js` currently hardcodes `http://localhost:8089`. Target: `process.env.REACT_APP_API_BASE_URL || "http://localhost:8089"` with `/api/v1` endpoints.

## 1. Auth & User (`user` module)

| Frontend File | Current Endpoint | Target `/api/v1` Endpoint | Change Summary |
|---|---|---|---|
| `store/Auth/Action.js:14` | `POST /auth/signin` | `POST /api/v1/auth/signin` | Standardized `AuthResponse` + `401 ErrorResponse` |
| `store/Auth/Action.js:31` | `POST /auth/sendMail` | `POST /api/v1/auth/password-reset/requests` | Fixes broken `/auth/sendMail` vs `/auth/request/{email}` mismatch! |
| `store/Auth/Action.js:47` | `POST /auth/jobSeeker/signup` | `POST /api/v1/auth/job-seekers/signup` | Returns `409 Conflict` instead of `200` on duplicate email |
| `store/Auth/Action.js:67` | `POST /auth/company/signup` | `POST /api/v1/auth/companies/signup` | Returns `409 Conflict` instead of `200` on duplicate email |
| `store/Auth/Action.js:86` | `GET /api/company/findProfile` | `GET /api/v1/companies/me` | JWT-scoped company admin profile |
| `store/Auth/Action.js:103` | `GET /api/jobSeekers/findProfile` | `GET /api/v1/job-seekers/me` | Fixes non-existent `/findProfile` vs `/findProfileForJobSeekerItSelf` mismatch! |
| `store/Auth/Action.js:119` | `GET /api/user/findByJwt` | `GET /api/v1/users/me` | Authenticated user summary from `SecurityContext` |
| `store/location/Action.js:7` | `GET /auth/findAllValues` | `GET /api/v1/locations` | Public lookup endpoint |
| `store/Search/Action.js:8` | `POST /api/user/search?query=...` | `GET /api/v1/users?query=...` | Idempotent `GET` search |
| `store/*/Action.js` | `PUT /api/user/updateContacts` | `PUT /api/v1/users/me/contacts` | Consistent single update returning `UserVTO` |

## 2. Catalog (`catalog` module)

| Frontend File | Current Endpoint | Target `/api/v1` Endpoint | Change Summary |
|---|---|---|---|
| `store/skills/Action.js:9` | `GET /api/skills/findAll` | `GET /api/v1/catalog/skills` | Paginated/filtered list |
| `store/qualifications/Action.js:8` | `GET /api/qualification/findAll` | `GET /api/v1/catalog/qualifications` | Paginated/filtered list |
| `store/fields/Action.js:11` | `GET /api/fields/findAll` | `GET /api/v1/catalog/fields` | Canonical fields |
| `store/fields/Action.js:22` | `GET /api/fields/findAllForCompany` | `GET /api/v1/catalog/fields?availableForCompany=true` | Filtered fields |
| `store/Jobs/Action.js:7` | `GET /api/jobModel/findAllAndCheckForEachCompany` | `GET /api/v1/catalog/job-templates` | Job templates + company check |

## 3. Company & Employer (`company` module)

| Frontend File | Current Endpoint | Target `/api/v1` Endpoint | Change Summary |
|---|---|---|---|
| `store/company/Action.js:31` | `POST /api/company/createEmployer` | `POST /api/v1/companies/me/employers` | Returns `201 Created` / `409 Conflict` |
| `store/company/Action.js:50` | `POST /api/company/giveEmployerFields` | `POST /api/v1/employers/{employerId}/fields` | Scoped to owning company |
| `store/company/Action.js:64` | `DELETE /api/company/deleteEmployerWithId/{id}` | `DELETE /api/v1/companies/me/employers/{employerId}` | Ownership enforced, `204 No Content` |
| `store/company/Action.js:75` | `GET /api/employer/findAll/{compId}` | `GET /api/v1/companies/{companyId}/employers` | Clean resource path |
| `store/company/Action.js:85` | `GET /api/companyProfile/getInfo/{compId}` | `GET /api/v1/companies/{companyId}/profile` | Clean resource path |
| `store/company/Action.js:95` | `PUT /api/company/update` | `PUT /api/v1/companies/me` | Ownership enforced |
| `store/company/Action.js:106,116` | `POST /api/company/createField`, `/createField2` | `POST /api/v1/companies/me/fields` | Consolidates `createField` & `createField2` |
| `store/company/Action.js:127` | `GET /api/company/findComapnyFields/{compId}` | `GET /api/v1/companies/{companyId}/fields` | Fixes typo `Comapny` & empty `skillsName` stream bug |
| `store/company/Action.js:137` | `DELETE /api/companyField/delete/{fieldId}` | `DELETE /api/v1/company-fields/{fieldId}` | Ownership enforced |
| `store/company/Employer/Action.js:17` | `GET /api/employer/findAllPosts/{empId}` | `GET /api/v1/employers/{employerId}/posts` | Clean nested resource |
| `store/company/Employer/Action.js:27` | `GET /api/employer/findFields/{empId}` | `GET /api/v1/employers/{employerId}/fields` | Clean nested resource |
| `store/company/Employer/Action.js:38` | `GET /api/employerProfile/getInfo/{empId}` | `GET /api/v1/employers/{employerId}/profile` | Clean nested resource |
| `store/company/Employer/Action.js:49` | `PUT /api/employer/update` | `PUT /api/v1/employers/me` | Authenticated employer update |

## 4. Job Seeker (`job-seeker` module)

| Frontend File | Current Endpoint | Target `/api/v1` Endpoint | Change Summary |
|---|---|---|---|
| `store/JobSeeker/Action.js:26` | `GET /api/jobSeekers/findSkillsAndQualificationsForuserItself/{userId}` | `GET /api/v1/job-seekers/me/skills-qualifications` | Derived from JWT |
| `store/JobSeeker/Action.js:45` | `GET /api/jobSeekers/findAllApplications/{userId}` | `GET /api/v1/job-seekers/me/applications` | Derived from JWT |
| `store/JobSeeker/Action.js:62` | `DELETE /api/jobSeekers/delete-Application/{id}` | `DELETE /api/v1/applications/{applicationId}` | Ownership enforced |
| `store/JobSeeker/Action.js:89` | `POST /api/jobSeekers/save-skills-qualifications` | `PUT /api/v1/job-seekers/me/skills-qualifications` | Idempotent update |
| `store/JobSeeker/Action.js:108` | `GET /api/jobSeekerProfile/getInfo/{userId}` | `GET /api/v1/job-seekers/{jobSeekerId}/profile` | Public/authenticated profile view |
| `store/JobSeeker/Action.js:119` | `PUT /api/jobSeekers/update` | `PUT /api/v1/job-seekers/me` | Derived from JWT |

## 5. Posts, Applications & Matching (`post`, `application`, `matching` modules)

| Frontend File | Current Endpoint | Target `/api/v1` Endpoint | Change Summary |
|---|---|---|---|
| `store/Post/Action.js:36,47` | `POST /api/employer/post`, `/postWithJob` | `POST /api/v1/posts` | Unified structured post creation |
| `store/Post/Action.js:58` | `PUT /api/employer/updatePost/{postId}` | `PUT /api/v1/posts/{postId}` | Ownership enforced |
| `store/Post/Action.js:71` | `GET /api/Post/findById/{postId}` | `GET /api/v1/posts/{postId}` | Fixes inverted `!Role.jobSeeker` match check |
| `store/Post/Action.js:83` | `GET /api/Post/findPostsWithProfileSkills/{userId}` | `GET /api/v1/matching/feed` | Ranked & deduplicated feed for authenticated seeker |
| `store/Post/Action.js:96` | `POST /api/Post/postSearch` | `POST /api/v1/posts/search` | Paginated `ResultSet<PostMatchListItem>` |
| `store/Post/Action.js:109` | `GET /api/Post/findPostsForCompany/{userId}` | `GET /api/v1/companies/{companyId}/posts` | Paginated company posts |
| `store/Post/Action.js:131` | `GET /api/Post/getBestApplications/{postId}` | `GET /api/v1/posts/{postId}/applications/ranked` | Ownership enforced |
| `store/Post/Action.js:143` | `DELETE /api/Post/deleteApplication/{id}` | `DELETE /api/v1/applications/{applicationId}` | Ownership enforced, fixes `private` controller bug |
| `store/Post/Action.js:154` | `PUT /api/Post/rejectApplication/{id}` | `PATCH /api/v1/applications/{applicationId}/reject` | Ownership enforced, fixes `private` controller bug |
| `store/Post/Action.js:165` | `PUT /api/Post/acceptApplication/{id}` | `PATCH /api/v1/applications/{applicationId}/accept` | Ownership enforced, async email notification |
| `store/Post/Action.js:176` | `POST /api/jobSeekers/apply` | `POST /api/v1/posts/{postId}/applications` | Enforces >=50% gate (`422` + gap report) & uniqueness |
| `store/Post/Action.js:200` | `DELETE /api/Post/companyDeletePost/{postId}` | `DELETE /api/v1/posts/{postId}` | Ownership enforced |
| `store/Post/recommededPost/Action.js:7` | `POST /api/Post/recommendation` | `POST /api/v1/matching/recommendations` | Dual payload: `recommendedPosts` + `recommendedCareerTitles` |
