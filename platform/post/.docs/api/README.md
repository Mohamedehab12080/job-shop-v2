# Post module — APIs

Source: [`postCotroller.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/controller/postCotroller.java), [`employerController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/controller/employerController.java)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `POST /api/employer/post`, `/api/employer/postWithJob` | `POST /api/v1/posts` | `250001` (`CREATE_POST`) | Creates post + 3NF skills/qualifications; emits `POST_PUBLISHED` |
| `PUT /api/employer/updatePost/{postId}` | `PUT /api/v1/posts/{postId}` | `250002` (`MANAGE_OWN_POST`) | Enforces employer/company ownership |
| `DELETE /api/Post/companyDeletePost/{postId}`, `/api/employer/deletePost/{id}` | `DELETE /api/v1/posts/{postId}` | `250002` | Consolidate duplicate delete endpoints + enforce ownership; emits `POST_DELETED` |
| `GET /api/Post/findById/{postId}`, `/api/employer/findPost/{id}` | `GET /api/v1/posts/{postId}` | `250003` (`READ_POST`) | Fixes inverted `!user.getUserType().equals(Role.jobSeeker)` check (`postCotroller:130`) |
| `POST /api/Post/postSearch` | `POST /api/v1/posts/search` | Authenticated | Paginated `ResultSet<PostMatchListItem>`; fixes `LocalDateTime.parse` bug |
| `GET /api/Post/findPostsForCompany/{id}`, `/findByCompanyProfileAdminId/{id}` | `GET /api/v1/companies/{companyId}/posts` | Authenticated | Consolidate company feeds |
| `GET /api/Post/findPostsForEmployer/{id}`, `/api/employer/findAllPosts/{id}` | `GET /api/v1/employers/{employerId}/posts` | Authenticated | Consolidate employer feeds |
| `GET /api/Post/findPostsWithProfileSkills/{id}`, `POST /api/Post/recommendation` | Moved to `matching` (`/api/v1/matching/feed`, `/recommendations`) | `270001` / `270002` | Separates recommendation engine from post CRUD |
| `GET /getBestApplications/{id}`, `PUT /acceptApplication/{id}`, `PUT /rejectApplication/{id}`, `DELETE /deleteApplication/{id}` | Moved to `application` (`/api/v1/posts/{postId}/applications/**`) | `260002` | Separates application workflow from post CRUD |
