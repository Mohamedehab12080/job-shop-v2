# Job Seeker module — APIs

OpenAPI specifications live in [`platform/job-seeker/_swagger/`](../../_swagger/) (`job-seeker-profile.yaml`, `job-seeker-inventory.yaml`) and generate `JobSeekerProfileController` and `JobSeekerInventoryController`.

| Legacy Method & Path | Implemented OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `GET /api/jobSeekers/findProfileForJobSeekerItSelf` | `GET /api/v1/job-seekers/me` | `240001` (`SC_MANAGE_SEEKER_PROFILE`) | Auto-provisions `js_job_seeker` & `js_job_seeker_profile` on first access |
| `GET /api/jobSeekers/findProfileForAnyUserView/{userId}`, `/api/jobSeekerProfile/getInfo/{id}` | `GET /api/v1/job-seekers/{jobSeekerId}/profile` | `240003` (`SC_READ_SEEKER_PROFILE`) | Consolidated public/employer profile projection |
| `PUT /api/jobSeekers/update` | `PUT /api/v1/job-seekers/me` | `240001` (`SC_MANAGE_SEEKER_PROFILE`) | Updates seeker + User account via `UserAccountService` |
| `PUT /api/jobSeekers/insertPicture/{id}` | `PUT /api/v1/job-seekers/me/picture` | `240001` (`SC_MANAGE_SEEKER_PROFILE`) | Caller derived from JWT |
| *(Unified `CVFile` & `jobSeekerCVFile`)* | `POST /api/v1/job-seekers/me/cvs`, `GET /api/v1/job-seekers/{jobSeekerId}/cvs`, `DELETE /api/v1/job-seekers/me/cvs/{cvId}` | `240001` / `240003` | Base64 validation + strict owner check (`403 JOB_SEEKER_SKILL-0002`) |
| `POST /api/jobSeekers/save-skills-qualifications` | `PUT /api/v1/job-seekers/me/skills-qualifications` | `240002` (`SC_MANAGE_SEEKER_SKILLS`) | Validates catalog IDs & reactivates soft-deleted entries cleanly |
| `GET /api/jobSeekers/findSkillsAndQualificationsForuserItself/{id}` | `GET /api/v1/job-seekers/me/skills-qualifications` | `240002` (`SC_MANAGE_SEEKER_SKILLS`) | Caller inventory from JWT |
| `GET /api/jobSeekers/findSkillsAndQualificationsForAnyUserView/{userId}` | `GET /api/v1/job-seekers/{jobSeekerId}/skills-qualifications` | `240003` (`SC_READ_SEEKER_PROFILE`) | Public/employer view |
| `DELETE /api/jobSeekers/delete-skill/{id}`, `/delete-qual/{id}` | `DELETE /api/v1/job-seekers/me/skills/{skillId}`, `.../qualifications/{qualificationId}` | `240002` (`SC_MANAGE_SEEKER_SKILLS`) | Strict ownership check (`403` on cross-seeker attempt); no false-positive `"Deleted Successfully"` |
