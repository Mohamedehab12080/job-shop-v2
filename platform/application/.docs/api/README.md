# Application module — APIs

| Current Method & Path | Legacy Controller | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|---|
| `POST /api/jobSeekers/apply` | `jobSeekerRestController` | `POST /api/v1/posts/{postId}/applications` | `260001` (`SUBMIT_APPLICATION`) | Enforces `matchRatio >= 0.50` (`422` + gap report) and `(job_seeker_id, post_id)` uniqueness (`409`) |
| `GET /api/jobSeekers/check-apply/{jobSeekerId}/{postId}` | `jobSeekerRestController` | `GET /api/v1/posts/{postId}/applications/eligibility` | `260001` | Returns eligibility + match preview for authenticated seeker |
| `GET /api/jobSeekers/findAllApplications/{id}` | `jobSeekerRestController` | `GET /api/v1/job-seekers/me/applications` | `260001` | Paginated seeker applications |
| `DELETE /api/jobSeekers/delete-Application/{appId}`, `/api/Post/deleteApplication/{id}` | `jobSeekerRestController`, `postCotroller` | `DELETE /api/v1/applications/{applicationId}` | `260001` / `260002` | Ownership enforced |
| `GET /api/Post/getBestApplications/{id}` | `postCotroller` | `GET /api/v1/posts/{postId}/applications/ranked` | `260002` (`REVIEW_APPLICATIONS`) | Enforces post ownership |
| `PUT /api/Post/acceptApplication/{id}` | `postCotroller` | `PATCH /api/v1/applications/{applicationId}/accept` | `260002` | Updates `ApplicationStatus.ACCEPTED`, emits `APPLICATION_DECIDED` |
| `PUT /api/Post/rejectApplication/{id}` | `postCotroller` | `PATCH /api/v1/applications/{applicationId}/reject` | `260002` | Updates `ApplicationStatus.REJECTED`, emits `APPLICATION_DECIDED` |
