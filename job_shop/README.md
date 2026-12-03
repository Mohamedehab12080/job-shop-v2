# JobShop Frontend (`job_shop_front_end`)

Modern React 18 SPA for the JobShop intelligent career matching and structured recruitment platform, integrated strictly with the backend OpenAPI v1 contracts (`platform/*/_swagger/*.yaml`) and the Hybrid AI Matching Engine.

## Documentation & Governance

All frontend architecture conventions, tracked review concerns, implementation plans, and API contracts live inside this workspace:

- [`.kodra/conventions/README.md`](./.kodra/conventions/README.md) — Architecture, Swagger/OpenAPI integration, state management, RBAC routing, UI design system, file storage, and testing standards.
- [`.kodra/concerns/README.md`](./.kodra/concerns/README.md) — Frontend audit concerns (`FE-01`–`FE-09`) and resolution tracking.
- [`.kodra/plans/01-frontend-modernization-plan.md`](./.kodra/plans/01-frontend-modernization-plan.md) — Phased delivery roadmap across pull requests.
- [`.docs/api-migration-map.md`](./.docs/api-migration-map.md) — Complete legacy-to-`/api/v1/**` OpenAPI endpoint mapping.
- [`.docs/architecture-overview.md`](./.docs/architecture-overview.md) — Component layers, Redux store, file handling, and routing architecture.

## Quick Start

```bash
npm install
npm start
```

Configure the backend API URL (defaults to `http://localhost:8089`) via `.env.local`:

```env
REACT_APP_API_BASE_URL=http://localhost:8089
```

## Verification Commands

```bash
npm test -- --watchAll=false
npm run build
```
