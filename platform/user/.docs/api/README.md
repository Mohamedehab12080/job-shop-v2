# User module — APIs

Catalog of current REST/MVC endpoints and target `/api/v1` OpenAPI contracts.

## 1. Auth & Password Reset (`authController`)

Source: [`authController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/controllers/authController.java)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `POST /auth/jobSeeker/signup` | `POST /api/v1/auth/job-seekers/signup` | Public | Registers Job Seeker, returns 24h JWT; target returns `409 Conflict` on duplicate email |
| `POST /auth/company/signup` | `POST /api/v1/auth/companies/signup` | Public | Registers Company Admin, returns 24h JWT |
| `POST /auth/signin` | `POST /api/v1/auth/signin` | Public | Authenticates via BCrypt, returns JWT with `roles` + `scopes` |
| `POST /auth/request/{email}` | `POST /api/v1/auth/password-reset/requests` | Public | Publishes `PASSWORD_RESET_REQUESTED` via `lib/mq`; frontend previously called non-existent `/auth/sendMail` |
| `POST /auth/reset` | `POST /api/v1/auth/password-reset/confirm` | Reset JWT | Validates `purpose=PASSWORD_RESET` token and updates BCrypt hash |
| `POST /auth/verify` | `POST /api/v1/auth/verify-email` | Public | Verifies email token (`StatusResponseVTO`) |
| `GET /auth/findAll`, `/auth/findAllValues` | `GET /api/v1/locations`, `/api/v1/locations/values` | Public | Returns available location strings/objects (`LocationController`) |

## 2. User Profile & Follow (`userController`, `realUserController`)

Sources: [`userController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/controllers/userController.java), [`realUserController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/User/realUserController.java)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `GET /api/user/findByJwt` | `GET /api/v1/users/me` | `210001` (`READ_SELF`) | Authenticated user DTO |
| `GET /api/user/find/{id}` | `GET /api/v1/users/{userId}` | Authenticated | Public profile view with follow status |
| `POST /api/user/search?query=` | `GET /api/v1/users?query=` | Authenticated | Search users by name/email |
| `PUT /api/user/updateContacts` | `PUT /api/v1/users/me/contacts` | `210002` (`UPDATE_CONTACTS`) | Fixes double-execution bug in `userController:133-135` |
| `PUT /api/user/follow/{userId}` | `PUT /api/v1/users/{userId}/follow` | `210003` (`FOLLOW_USER`) | Toggles follow/unfollow via `usr_follow` |
| `POST /api/user/createFollow`, `GET /api/user/getAll`, `/getFollowers*`, `/getFollowings*` | Consolidated into `/api/v1/users/{userId}/followers`, `/followings` | Authenticated | Retire duplicate legacy endpoints in `realUserController` |
| `POST /api/user/insert`, `GET /api/user/all*` | **Retired** | — | Exposed raw `User` JPA entities including password hashes |

## 3. OpenAPI Code Generation (`_swagger/`)

- Specs & scripts: [`user-common.yaml`](../../_swagger/user-common.yaml), [`user-auth.yaml`](../../_swagger/user-auth.yaml), [`user-user.yaml`](../../_swagger/user-user.yaml), [`user-location.yaml`](../../_swagger/user-location.yaml), [`generate.bat`](../../_swagger/generate.bat), [`generate.sh`](../../_swagger/generate.sh).
- Generated models (`user-model`): `com.jobshop.platform.user.model.generated.*` (`SignupJobSeekerRequest`, `SignupCompanyRequest`, `SigninRequest`, `PasswordResetRequest`, `PasswordResetConfirmRequest`, `UpdateContactsRequest`, `AuthResponseVTO`, `UserProfileVTO`, `FollowToggleVTO`, `LocationVTO`, `StatusResponseVTO`).
- Generated controller interfaces (`user-core`): `com.jobshop.platform.user.controller.generated.{AuthController,UserController,LocationController}` implemented by `{AuthControllerImpl,UserControllerImpl,LocationControllerImpl}`.

## 4. Legacy Thymeleaf MVC Controllers (Scheduled for Retirement)

- `homeController` (`/`), `registrationController` (`/register/*`), `homeRestController` (`/homeRest/Entered`), `allTests/testController` (`/hello`) — replaced by React SPA (`job_shop/`) and OpenAPI REST flows.
