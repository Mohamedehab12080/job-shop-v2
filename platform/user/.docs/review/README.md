# User module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Resolved in platform/user]` | High | JWT signing key is hardcoded and `JwtProvider` omits role/scope claims while `JwtTokenValidator` parses `"null"` authorities |
| `02` | `[Resolved in platform/user]` | High | `realUserController` exposes raw `User` JPA entities (including password hashes) on `/api/user/all*` and `/insert` |
| `03` | `[Resolved in platform/user]` | High | `RoleHierarchyImpl` uses unprefixed `"Admin > Employer > jobSeeker"` and `User.role` persists as ordinal integer |
| `04` | `[Resolved in platform/user]` | Medium | Duplicate `user_followers` / `user_followings` `@ManyToMany` tables alongside `Follow` entity |
| `05` | `[Resolved in platform/user]` | Medium | `authController` returns `HTTP 200` with `status=false` on duplicate email and `userController.updateContacts` executes `updateUSer` twice |
| `06` | `[Resolved in platform/user — Frontend Phase 7]` | Medium | Frontend `store/Auth/Action.js` calls `/auth/sendMail`, while backend exposes `/api/v1/auth/password-reset/requests` |
| `07` | `[Pending — Legacy Cleanup Phase 6]` | Low | Legacy Thymeleaf controllers (`homeController`, `registrationController`) and legacy package remain until Phase 6 cutover |
