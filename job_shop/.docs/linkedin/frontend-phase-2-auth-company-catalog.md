# Frontend Phase 2 — Authentication Flows, Role-Aware App Shell, Catalog & Company Portals

In **Frontend Phase 2**, we turned our Phase 1 foundation into a unified multi-role portal serving **Platform Admins**, **Company Admins**, **Employers**, and **Job Seekers** from one responsive shell ([`AppLayout.jsx`](../../src/components/layout/AppLayout.jsx)).

---

## Architecture Diagram — Role-Driven Workspace Routing

```mermaid
flowchart TB
    AUTH["Public Auth Routes<br/>/signin · /signup · /verify-email · /request-reset · /reset-password/:token"] -->|"AuthResponseVTO JWT"| SHELL["AppLayout<br/>Sidebar + TopBar Bell Badge + Discovery Rail"]

    SHELL -->|"ROLE_ADMIN"| ADMIN["/admin/catalog<br/>Skills · Qualifications · Fields · Job Templates<br/>+ AI Model Retrain"]
    SHELL -->|"ROLE_COMPANY_ADMIN"| COMP["/company/dashboard<br/>Profile · Company Fields · Employers &amp; Assignments"]
    SHELL -->|"ROLE_EMPLOYER"| EMP["/employer/workspace<br/>Profile · Assigned Fields · Published Posts"]
    SHELL -->|"Authenticated Member"| SOCIAL["/profile &amp; /users/:userId &amp; /companies/:companyId<br/>Contacts · Followers / Followings"]
```

---

## Key Capabilities Delivered

1. **Complete Identity Lifecycle (`src/pages/auth/`):**
   - Split-hero `AuthLandingPage` supporting dual signup (`Job Seeker` vs `Company Admin`), backend location autocomplete (`GET /api/v1/locations/values`), and optional domain-`2101` avatar upload.
   - Dedicated public flows for `/verify-email?token=`, `/request-reset`, and `/reset-password/:token`.
2. **Responsive App Shell & People Discovery (`AppLayout.jsx`, `RightDiscoveryRail.jsx`):**
   - Role-filtered left navigation drawer, top bar with live Notification unread counter badge & light/dark theme toggle, and sticky right discovery rail with live member search (`GET /api/v1/users`) and one-click follow toggles.
3. **Platform Admin Catalog & AI Retrain (`/admin/catalog`):**
   - Tabbed management for bilingual `TitleTO`/`DescriptionTO` **Skills**, **Qualifications**, **Career Fields**, and **Job Templates** plus one-click ML retraining (`POST /api/v1/matching/ai/retrain`).
4. **Multi-Tenant Company Admin & Employer Portals (`/company/dashboard`, `/employer/workspace`):**
   - Company profile editor, Company Field customization (filtering available catalog fields, skills, qualifications, and templates), Employer account provisioning (`POST /api/v1/companies/me/employers`), granular field assignment, and safe delete confirmations (`ConfirmDialog`).

---

## Ready-to-Post LinkedIn Copy

> **Frontend Modernization — Phase 2: Multi-Tenant Dashboards, RBAC Routing & Catalog Governance**
>
> With the API & security transport in place, Phase 2 focused on giving all 4 personas in JobShop a fast, cohesive workspace:
>
> 1️⃣ **Full Auth Lifecycle:** Sign in, Seeker & Company signup with location lookup and avatar upload, email token verification, and password reset confirmation.
> 2️⃣ **Adaptive App Shell:** Responsive navigation rail + sticky people discovery rail with live user search, follow toggles, theme switching, and an unread notification badge.
> 3️⃣ **Admin Governance (`/admin/catalog`):** Bilingual CRUD over Skills, Qualifications, Fields, Job Templates, plus live Hybrid AI retraining trigger.
> 4️⃣ **Company & Employer Portals (`/company/dashboard`, `/employer/workspace`):** Company domain curation, template selection, recruiter provisioning, and scoped field assignment.
>
> Every route is protected cleanly via role guards (`ProtectedRoute`) matching our Spring Security scopes 1:1.
>
> `#ReactJS #MaterialUI #TailwindCSS #MultiTenant #RBAC #FullStack #SoftwareEngineering`
