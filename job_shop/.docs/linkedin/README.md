# JobShop Frontend (`job_shop_front_end`) — LinkedIn Showcase Posts

Engineering showcase posts documenting each phase of the `job_shop_front_end` React 18 modernization against backend OpenAPI v1 contracts (`platform/*/_swagger/*.yaml`), complete with presentation diagrams, architectural patterns, and test results.

| Phase | Feature Focus | Architectural Patterns Discussed | Post File |
|---|---|---|---|
| **Phase 1** | Governance (`.kodra/`), Package Rename & OpenAPI v1 Core | Dynamic JWT & `401` Axios Interceptors, Normalized `ErrorVTO`, RBAC Helper Layer, Domain File Validation | [frontend-phase-1-kodra-and-foundation.md](frontend-phase-1-kodra-and-foundation.md) |
| **Phase 2** | Auth Flows, Responsive App Shell, Catalog & Company/Employer Portals | Role-Driven Sidebar Navigation, Email Verification & Reset Flows, Admin Catalog Governance, Multi-Tenant Employer Provisioning | [frontend-phase-2-auth-company-catalog.md](frontend-phase-2-auth-company-catalog.md) |
| **Phase 3** | Seeker Inventory & CVs, 3NF Posts, Hybrid AI Studio & Eligibility Gate | Disk-Backed FID Upload/Download (`domainId=2403/2501`), Pre-Apply `>=50%` Gate, Ranked Review, In-App Notification Inbox, `ErrorBoundary` | [frontend-phase-3-seeker-matching-applications.md](frontend-phase-3-seeker-matching-applications.md) |
