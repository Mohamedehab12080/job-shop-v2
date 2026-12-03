# Post module — APIs

OpenAPI specifications live in [`platform/post/_swagger/`](../../_swagger/) (`post-management.yaml`, `post-common.yaml`) and generate `PostController`.

| Legacy Method & Path | Implemented OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `POST /api/employer/post`, `/api/employer/postWithJob` | `POST /api/v1/posts` | `250001` (`SC_CREATE_POST`) | Verifies assigned field (`400 POST-0003`), persists 3NF skills/quals, emits `POST_PUBLISHED` (`250101`) |
| `PUT /api/employer/updatePost/{postId}` | `PUT /api/v1/posts/{postId}` | `250002` (`SC_MANAGE_OWN_POST`) | Enforces employer/company ownership (`403 POST-0002`); emits `POST_PUBLISHED` update |
| `DELETE /api/Post/companyDeletePost/{postId}`, `/api/employer/deletePost/{id}` | `DELETE /api/v1/posts/{postId}` | `250002` (`SC_MANAGE_OWN_POST`) | Soft-deletes post, enforces ownership (`403 POST-0002`), emits `POST_DELETED` (`250102`) |
| `GET /api/Post/findById/{postId}`, `/api/employer/findPost/{id}` | `GET /api/v1/posts/{postId}` | `250003` (`SC_READ_POST`) | Fixes inverted `!Role.jobSeeker` bug (`404 POST-0001` when deleted/missing) |
| `POST /api/Post/postSearch` | `POST /api/v1/posts/search` | `250003` (`SC_READ_POST`) | `PostQueryBuilder` (`AbstractQueryBuilderV2`) + `LocalDate.parse` (`yyyy-MM-dd`) |
| `GET /api/Post/findPostsForCompany/{id}`, `/findByCompanyProfileAdminId/{id}` | `GET /api/v1/companies/{companyId}/posts` | `250003` (`SC_READ_POST`) | Consolidated active company feed |
| `GET /api/Post/findPostsForEmployer/{id}`, `/api/employer/findAllPosts/{id}` | `GET /api/v1/employers/{employerId}/posts` | `250003` (`SC_READ_POST`) | Consolidated active employer feed |
