# Routing & Role-Based Access Control (RBAC)

`job_shop_front_end` defines explicit public vs. authenticated routes enforced through `ProtectedRoute`.

## Roles

- `ROLE_ADMIN` — Platform Catalog (`skills`, `qualifications`, `fields`, `job-templates`) and AI Model Retrain (`POST /api/v1/matching/ai/retrain`).
- `ROLE_COMPANY_ADMIN` (alias `COMPANY`) — Company Profile (`GET/PUT /api/v1/companies/me`), Company Fields (`POST/PUT/DELETE`), Employer provisioning & field assignment, Company job posts feed.
- `ROLE_EMPLOYER` — Employer profile (`PUT /api/v1/employers/me`), assigned fields, Post create/edit/delete, Ranked Applicant Review (`GET /api/v1/posts/{postId}/applications/ranked`, accept/reject).
- `ROLE_JOB_SEEKER` (alias `JOB_SEEKER`) — Job Seeker profile, Inventory (skills & qualifications), Disk-backed CVs, Matching Feed (`GET /api/v1/matching/feed`), AI Career & Skill-Gap Recommendations, Pre-apply Eligibility check & Apply, Application tracking & withdrawal.

## Route Matrix

| Route | Access | View |
|---|---|---|
| `/signin`, `/signup` | Public (redirect `/` if signed in) | Signin & Dual-role Signup (Seeker / Company) |
| `/verify-email` | Public (`?token=`) | Email verification confirmation |
| `/request-reset`, `/reset-password/:token` | Public | Password reset request & confirmation |
| `/` | Authenticated (any role) | Role landing workspace (Matched Feed for Seeker, Overview/Posts for Company/Employer, Catalog Overview for Admin) |
| `/posts/search` | Authenticated (any role) | Advanced 3NF job search (`POST /api/v1/posts/search`) |
| `/posts/:postId` | Authenticated (any role) | Full post details, eligibility check (Seeker), ranked applicants (Employer/Company) |
| `/recommendations` | `ROLE_JOB_SEEKER` | Hybrid AI Career & Post Recommendation Studio |
| `/applications` | `ROLE_JOB_SEEKER` | My Applications & Withdrawal + Snapshot CV download |
| `/seeker/profile` | `ROLE_JOB_SEEKER` (+ public profile view `/job-seekers/:jobSeekerId`) | Profile, Skills/Qualifications Matrix, CV Manager |
| `/company/dashboard` | `ROLE_COMPANY_ADMIN` | Company Profile, Fields & Job Templates, Employers Provisioning |
| `/companies/:companyId` | Authenticated | Public Company Showcase & Open Roles |
| `/employer/workspace` | `ROLE_EMPLOYER` | Assigned Fields, Post Composer & Ranked Candidate Review |
| `/admin/catalog` | `ROLE_ADMIN` | Skills, Qualifications, Fields, Job Templates + AI Retrain |
| `/notifications` | Authenticated | In-app notification inbox (`unreadOnly`, mark read / read-all) |
| `/profile`, `/users/:userId` | Authenticated | User Profile, Contacts Editor, Follow Graph |
