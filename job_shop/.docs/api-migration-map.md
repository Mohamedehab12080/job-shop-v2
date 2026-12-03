# Frontend (`job_shop_front_end`) to Backend OpenAPI v1 Contract Map

Authoritative mapping between every legacy `job_shop` call and the frozen backend OpenAPI v1 contracts (`../platform/*/_swagger/*.yaml`).

> **Base URL:** `process.env.REACT_APP_API_BASE_URL || "http://localhost:8089"` with dynamic `Authorization: Bearer <token>` and `Accept-Language: EN|AR`.

## 1. Auth & User (`platform/user/_swagger/`)

| Operation | Method & Path | Request Body / Params | Response VTO |
|---|---|---|---|
| `signupJobSeeker` | `POST /api/v1/auth/job-seekers/signup` | `SignupJobSeekerRequest` | `201 AuthResponseVTO` |
| `signupCompany` | `POST /api/v1/auth/companies/signup` | `SignupCompanyRequest` | `201 AuthResponseVTO` |
| `signin` | `POST /api/v1/auth/signin` | `SigninRequest` | `200 AuthResponseVTO` |
| `verifyEmail` | `POST /api/v1/auth/verify-email` | `?token=` | `200 StatusResponseVTO` |
| `requestPasswordReset` | `POST /api/v1/auth/password-reset/requests` | `PasswordResetRequest` | `202 StatusResponseVTO` |
| `confirmPasswordReset` | `POST /api/v1/auth/password-reset/confirm` | `PasswordResetConfirmRequest` | `200 StatusResponseVTO` |
| `getCurrentUser` | `GET /api/v1/users/me` | — | `200 UserProfileVTO` |
| `getUserById` | `GET /api/v1/users/{userId}` | `userId` | `200 UserProfileVTO` |
| `searchUsers` | `GET /api/v1/users` | `?query=&page=&size=` | `200 UserProfileVTO[]` |
| `updateContacts` | `PUT /api/v1/users/me/contacts` | `UpdateContactsRequest` | `200 UserProfileVTO` |
| `toggleFollow` | `PUT /api/v1/users/{userId}/follow` | `userId` | `200 FollowToggleVTO` |
| `getFollowers` | `GET /api/v1/users/{userId}/followers` | `userId` | `200 UserProfileVTO[]` |
| `getFollowings` | `GET /api/v1/users/{userId}/followings` | `userId` | `200 UserProfileVTO[]` |
| `findAllLocations` | `GET /api/v1/locations` | — | `200 LocationVTO[]` |
| `findAllLocationValues` | `GET /api/v1/locations/values` | — | `200 string[]` |

## 2. Catalog (`platform/catalog/_swagger/`)

| Operation | Method & Path | Params / Body | Response VTO |
|---|---|---|---|
| `getSkills` / `createSkill` / `getSkillById` | `GET / POST /api/v1/catalog/skills`, `GET /{id}` | `?query=&page=&size=` / `SkillDTO` | `SkillVTO[]` / `SkillVTO` |
| `getQualifications` / `createQualification` / `getQualificationById` | `GET / POST /api/v1/catalog/qualifications`, `GET /{id}` | `?query=&page=&size=` / `QualificationDTO` | `QualificationVTO[]` / `QualificationVTO` |
| `getFields` / `createField` / `getFieldById` | `GET / POST /api/v1/catalog/fields`, `GET /{id}` | `?query=&availableForCompany=&page=&size=` / `FieldDTO` | `FieldVTO[]` / `FieldVTO` |
| `getJobTemplates` / `createJobTemplate` / `getJobTemplateById` | `GET / POST /api/v1/catalog/job-templates`, `GET /{id}` | `?query=&fieldId=&companyScope=&page=&size=` / `JobTemplateDTO` | `JobTemplateVTO[]` / `JobTemplateVTO` |
| `getJobTemplateSkills` / `Qualifications` | `GET /api/v1/catalog/job-templates/{id}/{skills,qualifications}` | `id` | `SkillVTO[]` / `QualificationVTO[]` |

## 3. Company & Employer (`platform/company/_swagger/`)

| Operation | Method & Path | Params / Body | Response VTO |
|---|---|---|---|
| `getMyCompany` / `updateMyCompany` | `GET / PUT /api/v1/companies/me` | `UpdateCompanyProfileRequest` | `CompanyProfileVTO` |
| `getCompanyProfile` | `GET /api/v1/companies/{companyId}/profile` | `companyId` | `CompanyProfileVTO` |
| `createCompanyField` / `getCompanyFields` | `POST /api/v1/companies/me/fields`, `GET /api/v1/companies/{companyId}/fields` | `CreateCompanyFieldRequest` | `CompanyFieldVTO` / `[]` |
| `updateCompanyField` / `deleteCompanyField` / `getCompanyFieldJobs` | `PUT / DELETE /api/v1/company-fields/{fieldId}`, `GET .../jobs` | `UpdateCompanyFieldRequest` | `CompanyFieldVTO` / `CompanyStatusVTO` / `[]` |
| `provisionEmployer` / `getCompanyEmployers` / `deleteEmployer` | `POST /api/v1/companies/me/employers`, `GET /api/v1/companies/{companyId}/employers`, `DELETE /api/v1/companies/me/employers/{employerId}` | `ProvisionEmployerRequest` | `EmployerVTO` / `[]` / `CompanyStatusVTO` |
| `assignEmployerFields` / `getEmployerFields` / `getEmployerProfile` / `updateMyEmployerProfile` | `POST / GET /api/v1/employers/{employerId}/fields`, `GET /profile`, `PUT /api/v1/employers/me` | `AssignEmployerFieldsRequest` / `UpdateEmployerProfileRequest` | `EmployerFieldVTO[]` / `EmployerVTO` |

## 4. Job Seeker (`platform/job-seeker/_swagger/`)

| Operation | Method & Path | Params / Body | Response VTO |
|---|---|---|---|
| `getMyProfile` / `updateMyProfile` / `updateMyPicture` / `getProfileById` | `GET / PUT /api/v1/job-seekers/me`, `PUT /me/picture`, `GET /{jobSeekerId}/profile` | `UpdateJobSeekerProfileRequest` / `UpdatePictureRequest` | `JobSeekerProfileVTO` |
| `saveMyInventory` / `getMyInventory` / `getInventory` | `PUT / GET /api/v1/job-seekers/me/skills-qualifications`, `GET /{jobSeekerId}/skills-qualifications` | `SaveSkillsQualificationsRequest` | `JobSeekerInventoryVTO` |
| `deleteMySkill` / `deleteMyQualification` | `DELETE /api/v1/job-seekers/me/skills/{skillId}`, `DELETE .../qualifications/{qualificationId}` | path id | `JobSeekerStatusVTO` |
| `uploadMyCv` / `getJobSeekerCvs` / `deleteMyCv` | `POST /api/v1/job-seekers/me/cvs`, `GET /{jobSeekerId}/cvs`, `DELETE /me/cvs/{cvId}` | `UploadCvRequest` (`fid`, `fileName`, `contentType`) | `JobSeekerCvVTO` / `[]` |

## 5. Posts, Applications & Matching (`post`, `application`, `matching` `_swagger/`)

| Operation | Method & Path | Params / Body | Response VTO |
|---|---|---|---|
| `createPost` / `getPostById` / `updatePost` / `deletePost` | `POST /api/v1/posts`, `GET/PUT/DELETE /api/v1/posts/{postId}` | `PostDTO` | `PostVTO` / `PostStatusVTO` |
| `searchPosts` / `getCompanyPosts` / `getEmployerPosts` | `POST /api/v1/posts/search`, `GET /companies/{companyId}/posts`, `GET /employers/{employerId}/posts` | `PostSearchRequest` | `PostSearchPageVTO` / `PostVTO[]` |
| `getMatchedFeed` | `GET /api/v1/matching/feed` | `?page=&size=` | `MatchingFeedPageVTO` |
| `recommendBySkills` | `POST /api/v1/matching/recommendations` | `RecommendationRequest` (`skills`, `topK`, `threshold`) | `MatchingRecommendationVTO` |
| `retrainAiModel` | `POST /api/v1/matching/ai/retrain` (`ROLE_ADMIN`) | — | `AiRetrainResponseVTO` |
| `checkEligibility` | `GET /api/v1/posts/{postId}/applications/eligibility` | `postId` | `ApplicationEligibilityVTO` |
| `submitApplication` / `getMyApplications` / `withdrawApplication` | `POST /api/v1/posts/{postId}/applications`, `GET /job-seekers/me/applications`, `DELETE /api/v1/applications/{applicationId}` | `ApplyRequest` (`experience`, `cvId`) | `ApplicationVTO` / `ApplicationPageVTO` |
| `getRankedPostApplications` / `acceptApplication` / `rejectApplication` | `GET /api/v1/posts/{postId}/applications/ranked`, `PATCH /api/v1/applications/{applicationId}/{accept,reject}` | path id | `ApplicationVTO[]` / `ApplicationVTO` |

## 6. Notifications & File Storage (`notification`, `file` `_swagger/`)

| Operation | Method & Path | Params / Body | Response VTO |
|---|---|---|---|
| `getNotifications` / `markAsRead` / `markAllAsRead` | `GET /api/v1/notifications`, `PATCH /{notificationId}/read`, `PATCH /read-all` | `?unreadOnly=&page=&size=` | `NotificationPageVTO` / `NotificationVTO` / `MarkAllReadResponseVTO` |
| `uploadFile` | `POST /api/v1/files/domains/{domainId}/upload` | `multipart/form-data` (`file`) + `?language=` | `UploadFileVTO` (`fid`) |
| `uploadNewVersion` / `getAllVersions` | `POST /api/v1/files/{fid}/versions/upload`, `GET /{fid}/versions` | `multipart/form-data` (`file`) | `UploadFileVTO` / `FileVTO[]` |
| `downloadFile` / `getFileMetadata` / `deleteFile` | `GET /api/v1/files/{fid}/download`, `GET /api/v1/files/{fid}`, `DELETE /api/v1/files/{fid}` | `fid` + optional `?language=` | Binary Blob / `FileVTO` / `204` |
