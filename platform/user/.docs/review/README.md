# User module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Pending]` | High | JWT signing key is hardcoded and `JwtProvider` omits role/scope claims while `JwtTokenValidator` parses `"null"` authorities |
| `02` | `[Pending]` | High | `realUserController` exposes raw `User` JPA entities (including password hashes) on `/api/user/all*` and `/insert` |
| `03` | `[Pending]` | High | `RoleHierarchyImpl` uses unprefixed `"Admin > Employer > jobSeeker"` and `User.role` persists as ordinal integer |
| `04` | `[Pending]` | Medium | Duplicate `user_followers` / `user_followings` `@ManyToMany` tables alongside `Follow` entity |
| `05` | `[Pending]` | Medium | `authController` returns `HTTP 200` with `status=false` on duplicate email and `userController.updateContacts` executes `updateUSer` twice |
| `06` | `[Pending]` | Medium | Frontend `store/Auth/Action.js` calls `/auth/sendMail`, while backend exposes `/auth/request/{email}` |
| `07` | `[Pending]` | Low | Legacy Thymeleaf controllers (`homeController`, `registrationController`) and typo `varification` remain in module |
