# Job Shop — Intelligent Job Recommendation & Skill-Gap Analysis Platform

Job Shop is a full-stack IT recruitment and skill-gap analysis platform built with **Java 17 / Spring Boot 3.4.5**, an **in-repo `lib/` shared infrastructure suite**, **MySQL 8 + Liquibase**, **ActiveMQ Artemis**, a **Python 3.12 ML Microservice** (NLTK, TF-IDF, Random Forest, Cosine Similarity), and a **React.js + Redux Thunk** frontend (`job_shop/`).

For architecture conventions and contributor guidelines, start at [`CLAUDE.md`](CLAUDE.md), [`.kodra/conventions/README.md`](.kodra/conventions/README.md), and the [Backend Final Review & Acceptance Report](docs/backend-final-review.md).

## Architecture Overview

```
React.js SPA (job_shop/)
        │  HTTPS / JSON + JWT Bearer
        ▼
Java Spring Boot Modular Monolith (jobshop/jobshop-app)
  ├── In-Repo Shared Infrastructure (lib/)
  │     └── common · security · rest · session · logger · sql-db-adapter · user-adapter · service-context · mq · proxy-adapter · ai-adapter · swagger · unit-test
  ├── Business Modules (platform/)
  │     └── user · catalog · company · job-seeker · post · application · matching · notification · file
  ├── OpenAPI 3.0 Contracts (_swagger/) + MapStruct + BusinessException
  ├── MySQL 8 (Liquibase-managed 3NF schema via jobshop/_liquibase)
  ├── ActiveMQ Artemis (lib/mq) ──▶ notification & AI corpus sync
  └── ai-matching-adapter ─────────▶ Python ML Microservice (ai-service/)
                                        └── TF-IDF + Random Forest + Hybrid Ranking
```

## Repository Structure

- [`CLAUDE.md`](CLAUDE.md) — Project entry point, `lib/` + `platform/` prefixes, guardrails, and build commands.
- [`docs/backend-final-review.md`](docs/backend-final-review.md) — Final backend architecture review, verification matrix, and acceptance sign-off (Phases 0–6 complete).
- [`.kodra/conventions/`](.kodra/conventions/README.md) — Backend architecture, `lib/` structure, embeddables/filters, Maven, code patterns, DB, Liquibase, OpenAPI, security, events, and docs conventions.
- [`.kodra/plans/`](.kodra/plans/01-modular-architecture-refactor.md) — Completed backend modular architecture roadmap (`Phases 0–6 [Done]`).
- [`.kodra/concerns/`](.kodra/concerns/README.md) — Cross-cutting architectural, security, JDK/Boot compatibility, and library resolutions (`G-01`–`G-09` `[Resolved]`).
- [`platform/.docs/`](platform/.docs/README.md) — Master documentation index for all 9 business modules (`user`, `catalog`, `company`, `job-seeker`, `post`, `application`, `matching`, `notification`, `file`).
- [`jobshop/jobshop-app/.docs/`](jobshop/jobshop-app/.docs/overview.md) — Executable assembly documentation, composition root wiring, and end-to-end verification flow.
- [`ai-service/.docs/`](ai-service/.docs/README.md) — Documentation for the Python ML recommendation microservice.
- [`job_shop/.docs/`](job_shop/.docs/api-migration-map.md) — React frontend Redux store to backend REST contract migration map.
- [`Documents/`](Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf) — Graduation project thesis reference (EELU, 2024).

## Core Capabilities (Thesis FR-01 – FR-10)

1. **Stateless JWT Auth & RBAC (`user`)**: Job Seeker & Company Admin registration, login, email verification, 1-hour JWT password reset, role hierarchy (`ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`), and user follow graph.
2. **Standardized Catalog (`catalog`)**: Canonical IT skills, qualifications/degrees, technical fields, and reusable job templates.
3. **Multi-Employer Company Governance (`company`)**: Company Admins define company fields with default skills/qualifications and delegate isolated `Employer` accounts.
4. **Candidate Profiles (`job-seeker`)**: Structured education, experience, skills, qualifications, and disk-backed CV references (`fileFid`).
5. **Centralized File Management (`file`)**: Domain-partitioned storage quotas, versioning, daily rollover FIDs, path-traversal hardening, and dual-mode `FileMgtProxyService` (`Local` / `REST`).
6. **Structured Job Postings & Search (`post`)**: Employer postings tied to company fields and JPA Metamodel `AbstractQueryBuilderV2` search.
7. **Application & Eligibility Gate (`application`)**: Deterministic ≥50% compatibility gate on `/apply`, instant remaining-skills diagnostics, immutable domain-`2601` CV snapshots, and employer shortlisting/accept/reject workflows.
8. **Dual-Layer Matching & AI Recommendation (`matching` + `ai-service`)**:
   - **Deterministic Ratio Engine**: $R(u,p) = \frac{|S_{match}| + |Q_{match}|}{|S_{match}| + |Q_{match}| + |S_{rem}| + |Q_{rem}|}$ with descending rank ordering and deduplication.
   - **ML Pipeline**: NLTK normalization, TF-IDF vectorization, Cosine Similarity, and Random Forest career title prediction.
9. **Async Notifications (`notification`)**: Artemis-driven email and in-app notifications on registration, password reset, new applications, and application decisions.
