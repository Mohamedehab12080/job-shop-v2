# 01. [Resolved] Inverted role check in `findPostById` and missing post ownership checks

- **Severity:** High | **Confidence:** High
- **Target:** [`postCotroller.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/controller/postCotroller.java#L130-L166)
- **Resolution:** Replaced by [`PostControllerImpl.java`](../../post-core/src/main/java/com/jobshop/platform/post/controller/PostControllerImpl.java) and [`PostServiceImpl.java`](../../post-core/src/main/java/com/jobshop/platform/post/core/service/PostServiceImpl.java): `GET /api/v1/posts/{postId}` grants `SC_READ_POST` (`250003`) to all roles including `ROLE_JOB_SEEKER`, and `updatePost` / `deletePost` enforce employer/company ownership (`403 POST-0002`). Verified by `PostModuleIntegrationTest` and `PostServiceUnitTest`.
