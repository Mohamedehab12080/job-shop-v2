# Job Seeker module — APIs

Source: [`jobSeekerRestController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/controller/jobSeekerRestController.java)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `GET /api/jobSeekers/findProfileForJobSeekerItSelf` | `GET /api/v1/job-seekers/me` | `240001` (`MANAGE_SEEKER_PROFILE`) | Fixes frontend mismatch calling `/api/jobSeekers/findProfile` |
| `GET /api/jobSeekers/findProfileForAnyUserView/{userId}`, `/api/jobSeekerProfile/getInfo/{jobSeekerId}` | `GET /api/v1/job-seekers/{jobSeekerId}/profile` | Authenticated | Consolidate duplicate profile views |
| `PUT /api/jobSeekers/update` | `PUT /api/v1/job-seekers/me` | `240001` | Updates authenticated seeker profile |
| `PUT /api/jobSeekers/insertPicture/{id}` | `PUT /api/v1/job-seekers/me/picture` | `240001` | Ownership derived from JWT |
| `POST /api/jobSeekers/save-skills-qualifications` | `PUT /api/v1/job-seekers/me/skills-qualifications` | `240002` (`MANAGE_SEEKER_SKILLS`) | Persists skill/qualification inventory |
| `GET /api/jobSeekers/findSkillsAndQualificationsForuserItself/{id}` | `GET /api/v1/job-seekers/me/skills-qualifications` | `240002` | Authenticated seeker inventory |
| `GET /api/jobSeekers/findSkillsAndQualificationsForAnyUserView/{userId}` | `GET /api/v1/job-seekers/{jobSeekerId}/skills-qualifications` | Authenticated | Public/employer view |
| `DELETE /api/jobSeekers/delete-skill/{jobSeekerSkillId}` | `DELETE /api/v1/job-seekers/me/skills/{skillId}` | `240002` | Ownership enforced; fixes bug returning `"Deleted Successfully"` with `false` on failure (`jobSeekerRestController:163`) |
| `DELETE /api/jobSeekers/delete-qual/{jobSeekerQualificationId}` | `DELETE /api/v1/job-seekers/me/qualifications/{qualificationId}` | `240002` | Ownership enforced |
| `POST /api/jobSeekers/apply`, `DELETE /delete-Application/{appId}`, `GET /check-apply/...`, `GET /findAllApplications/{id}` | Moved to `application` module (`/api/v1/applications/**`) | `260001` | Separates application lifecycle from seeker profile |
