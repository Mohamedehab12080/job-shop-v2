# File Upload & Download Conventions (`platform/file`)

`job_shop_front_end` replaces all third-party Cloudinary uploads (`UploadToCloudnary..js`) and raw Base64 payload blobs with direct integration against the backend `platform/file` service (`/api/v1/files/**`).

## 1. Domain Registry (`fl_domain_config`)

| `domainId` | Purpose | Max Size | Allowed Extensions |
|---|---|---|---|
| `2101` | User avatar / profile photos | `5 MB` | `jpg, jpeg, png, webp` |
| `2301` | Company logos & verification documents | `10 MB` | `jpg, jpeg, png, webp, pdf` |
| `2403` | Job Seeker CVs | `15 MB` | `pdf, doc, docx` |
| `2501` | Job Post banners & attachments | `10 MB` | `jpg, jpeg, png, webp` |
| `2601` | Submitted Application CV snapshots (backend internal copy) | `15 MB` | `pdf, doc, docx` |
| `2901` | General platform files | `15 MB` | `pdf, doc, docx, jpg, jpeg, png, webp` |

## 2. Frontend Upload & Download Flow

1. **Client Pre-validation (`src/utils/fileHelpers.js`):** Validate extension and byte size against the domain rules above before initiating network requests.
2. **Multipart Upload (`fileApi.uploadFile(domainId, file)`):**
   - `POST /api/v1/files/domains/{domainId}/upload` with `FormData` (`file`) -> returns `{ fid }`.
   - For CVs: chain `POST /api/v1/job-seekers/me/cvs` with `{ fid, fileName, contentType }` to link the FID to the seeker's CV inventory (`JobSeekerCvVTO`).
   - For user/post/company images: store either the authenticated download URL reference (`/api/v1/files/${fid}/download`) or `fid` in the profile/post DTO, and render images through `AuthenticatedFileImage` (`src/components/common/AuthenticatedFileImage.jsx`) which attaches the JWT header when fetching `/api/v1/files/{fid}/download` as a `Blob` (`URL.createObjectURL`).
3. **Authenticated File Download (`fileApi.downloadFileBlob(fid, fileName)`):** Never use unauthenticated `<a href="/api/v1/files/{fid}/download">` links that drop the `Authorization: Bearer` header! Always download via Axios (`responseType: "blob"`) with `fileApi.triggerBrowserDownload(...)`.
