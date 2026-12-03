# Job Shop — Intelligent Job Recommendation & Skill-Gap Analysis Platform

Job Shop is a full-stack IT recruitment and skill-gap analysis platform built with **Java / Spring Boot**, an **in-repo `lib/` infrastructure suite** (modeled on `D:\Projects\common lib`), **MySQL 8 + Liquibase**, **ActiveMQ Artemis**, a **Python 3.12 ML Microservice** (NLTK, TF-IDF, Random Forest, Cosine Similarity), and a **React.js + Redux Thunk** frontend (`job_shop/`).

For AI assistants and contributors, start at [`CLAUDE.md`](CLAUDE.md) and [`.kodra/conventions/README.md`](.kodra/conventions/README.md).

## Architecture Overview

```
React.js SPA (job_shop/)
        │  HTTPS / JSON + JWT Bearer
        ▼
Java Spring Boot Modular Monolith (jobshop/jobshop-app)
  ├── In-Repo Shared Infrastructure (lib/)
  │     └── common · security · rest · session · logger · sql-db-adapter · user-adapter · mq · service-context · proxy-adapter · ai-adapter · unit-test
  ├── Business Modules (platform/)
  │     └── user · catalog · company · job-seeker · post · application · matching · notification
  ├── OpenAPI 3.0 Contracts (_swagger/) + MapStruct + BusinessException
  ├── MySQL 8 (Liquibase-managed 3NF schema via jobshop/_liquibase)
  ├── ActiveMQ Artemis (lib/mq) ──▶ notification & AI corpus sync
  └── ai-matching-adapter ─────────▶ Python ML Microservice (ai-service/)
                                        └── TF-IDF + Random Forest + Cosine Sim (>= 0.60)
```

## Repository Structure

- [`CLAUDE.md`](CLAUDE.md) — AI assistant entry point, `lib/` + `platform/` prefixes, guardrails, and build commands.
- [`.kodra/conventions/`](.kodra/conventions/README.md) — Backend architecture, `lib/` structure, embeddables/filters, Maven, code patterns, DB, Liquibase, Swagger, security, events, and docs conventions.
- [`.kodra/plans/`](.kodra/plans/01-pims-architecture-refactor.md) — Phased PIMS-style architecture refactoring plan (integrating in-repo `lib/`).
- [`.kodra/concerns/`](.kodra/concerns/README.md) — Cross-cutting architectural, security, JDK/Boot compatibility, and library findings.
- [`platform/.docs/`](platform/.docs/README.md) — Master documentation index for all 8 business modules (`user`, `catalog`, `company`, `job-seeker`, `post`, `application`, `matching`, `notification`).
- [`ai-service/.docs/`](ai-service/.docs/README.md) — Documentation for the Python ML recommendation microservice.
- [`job_shop/.docs/`](job_shop/.docs/api-migration-map.md) — React frontend Redux store to backend REST contract migration map.
- [`Documents/`](Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf) — Graduation project thesis reference (EELU, 2024).

## Core Capabilities (Thesis FR-01 – FR-10)

1. **Stateless JWT Auth & RBAC (`user`)**: Job Seeker & Company Admin registration, login, email verification, 1-hour JWT password reset, role hierarchy (`ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`), and user follow graph.
2. **Standardized Catalog (`catalog`)**: Canonical IT skills, qualifications/degrees, technical fields, and reusable job templates.
3. **Multi-Employer Company Governance (`company`)**: Company Admins define company fields with default skills/qualifications and delegate isolated `Employer` accounts.
4. **Candidate Profiles (`job-seeker`)**: Structured education, experience, skills, qualifications, and CV attachments.
5. **Structured Job Postings & Search (`post`)**: Employer postings tied to company fields, `AbstractQueryBuilderV2` / JPA Specification search, and company/employer feeds.
6. **Application & Eligibility Gate (`application`)**: Deterministic ≥50% compatibility gate on `/apply`, instant remaining-skills diagnostics, and employer shortlisting/accept/reject workflows.
7. **Dual-Layer Matching & AI Recommendation (`matching` + `ai-service`)**:
   - **Deterministic Ratio Engine**: $R(u,p) = \frac{|S_{match}| + |Q_{match}|}{|S_{match}| + |Q_{match}| + |S_{rem}| + |Q_{rem}|}$ with descending rank ordering and deduplication.
   - **ML Pipeline**: NLTK normalization, TF-IDF vectorization, Cosine Similarity ($\ge 0.60$) against live & training rows, and Random Forest career title classification (95% test accuracy on $N = 261$ records).
8. **Async Notifications (`notification`)**: Artemis-driven email and in-app notifications on registration, password reset, new applications, and application decisions.
