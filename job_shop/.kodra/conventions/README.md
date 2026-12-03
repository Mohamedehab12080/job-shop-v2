# JobShop Frontend Conventions (`job_shop/.kodra/conventions/`)

Governance, architectural standards, OpenAPI contracts, RBAC rules, UI design tokens, file handling, and verification rules for the `job_shop_front_end` React application.

## Index

| Convention | Scope |
|---|---|
| [Architecture](./architecture.md) | Layered SPA layout (`api/`, `store/`, `utils/`, `context/`, `theme/`, `components/`), zero side-effects in UI components |
| [API & Swagger](./api-and-swagger.md) | 1:1 alignment with `platform/*/_swagger/*.yaml`, dynamic JWT interceptors, `ErrorVTO` parsing, env base URL |
| [State Management](./state-management.md) | Domain-scoped Redux slices/reducers, async status (`idle`/`loading`/`succeeded`/`failed`), request cancellation & normalization |
| [Routing & RBAC](./routing-and-rbac.md) | Role & scope guards (`ROLE_ADMIN`, `ROLE_COMPANY_ADMIN`, `ROLE_EMPLOYER`, `ROLE_JOB_SEEKER`), deep links, 401/403 redirects |
| [UI Design System](./ui-design-system.md) | MUI v5 + Tailwind v3 cohesive light/dark palette, typography, spacing, empty/loading/error states, accessibility |
| [File Handling](./file-handling.md) | Replacing Cloudinary/Base64 uploads with `platform/file` multipart upload (`domainId`) and FID streaming downloads |
| [Testing](./testing.md) | Jest + React Testing Library unit/integration suites and production build gate (`npm test`, `npm run build`) |

## Related Governance

- Concerns register: [`../concerns/README.md`](../concerns/README.md)
- Modernization plan: [`../plans/01-frontend-modernization-plan.md`](../plans/01-frontend-modernization-plan.md)
- API migration map: [`../../.docs/api-migration-map.md`](../../.docs/api-migration-map.md)
- Architecture overview: [`../../.docs/architecture-overview.md`](../../.docs/architecture-overview.md)
