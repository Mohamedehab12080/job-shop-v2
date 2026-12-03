# Company module — APIs

OpenAPI specifications live in [`platform/company/_swagger/`](../../_swagger/) (`company-admin.yaml`, `company-field.yaml`, `company-employer.yaml`) and generate `CompanyController`, `CompanyFieldController`, and `EmployerController`.

## 1. Company Admin & Fields (`CompanyControllerImpl`, `CompanyFieldControllerImpl`)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `GET /api/company/findProfile` | `GET /api/v1/companies/me` | `230001` (`MANAGE_COMPANY`) | Authenticated admin profile |
| `PUT /api/company/update` | `PUT /api/v1/companies/me` | `230001` (`MANAGE_COMPANY`) | Updates company profile |
| `GET /api/companyProfile/getInfo/{companyAdminId}` | `GET /api/v1/companies/{companyId}/profile` | Authenticated | Public/authenticated company profile |
| `POST /api/company/createField`, `/createField2` | `POST /api/v1/companies/me/fields` | `230001` | Consolidate duplicate endpoints |
| `GET /api/company/findComapnyFields/{compId}`, `/api/company/findAllFields`, `/api/companyField/findAll/{id}` | `GET /api/v1/companies/{companyId}/fields` | Authenticated | Fixes typo `Comapny` & empty stream `.filter()` bug (`companyAdminRestController:137`) |
| `PUT /api/companyField/update/{id}` | `PUT /api/v1/company-fields/{fieldId}` | `230001` | Ownership enforced |
| `DELETE /api/companyField/delete/{id}` | `DELETE /api/v1/company-fields/{fieldId}` | `230001` | Ownership enforced |
| `GET/POST /api/companyFieldJob/findByCompanyFieldId{id}` | `GET /api/v1/company-fields/{fieldId}/jobs` | Authenticated | Fixes missing `/` before `{id}` |

## 2. Employers (`companyAdminRestController`, `employerController`, `employerProfileController`)

| Current Method & Path | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|
| `POST /api/company/createEmployer` | `POST /api/v1/companies/me/employers` | `230002` (`PROVISION_EMPLOYER`) | Returns `201` / `409 Conflict` |
| `POST /api/company/giveEmployerFields` | `POST /api/v1/employers/{employerId}/fields` | `230002` | Ownership enforced |
| `DELETE /api/company/deleteEmployerWithId/{id}` | `DELETE /api/v1/companies/me/employers/{employerId}` | `230002` | Ownership enforced |
| `GET /api/employer/findAll/{compId}` | `GET /api/v1/companies/{companyId}/employers` | Authenticated | Company employer list |
| `GET /api/employer/findProfile/{id}`, `/api/employerProfile/getInfo/{empId}` | `GET /api/v1/employers/{employerId}/profile` | Authenticated | Consolidate duplicate profile endpoints |
| `PUT /api/employer/update` | `PUT /api/v1/employers/me` | `230003` (`EMPLOYER_SELF`) | Authenticated employer self-update |
| `GET /api/employer/findFields/{id}` | `GET /api/v1/employers/{employerId}/fields` | Authenticated | Assigned employer fields |
| `GET /api/employer/findById/{id}` | `GET /api/v1/employers/{employerId}` | Authenticated | Employer VTO |
| `POST /api/employer/post`, `/postWithJob`, `PUT /updatePost/{postId}`, `DELETE /deletePost/{id}`, `GET /findAllPosts/{id}`, `/findPost/{id}` | Moved to `post` module (`/api/v1/posts/**`) | `250001` / `250002` | Decouples `company` from `post` persistence |
