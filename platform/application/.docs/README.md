# Application module (`26`)

Candidate job application submission, deterministic ≥50% eligibility gating with remaining-skill diagnostics, duplicate prevention, and employer shortlisting / accept / reject workflow (Thesis FR-07, Figure 3.8).

- **Module Prefix:** `26` | **Target Table Prefix:** `app_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/Application/` + `/apply` & `/acceptApplication` / `/rejectApplication` endpoints

## Contents

- [APIs](api/README.md): Submit, withdraw, list, rank, accept, and reject applications.
- [Database](database/application-sql-structure.md): Current & target SQL tables and [entities](database/application-entity.md).
- [Domains & Errors](domain/README.md): `APPLICATION` (`2601`), `APPLICATION_SUBMITTED` (`260101`), `APPLICATION_DECIDED` (`260102`).
- [Sequence Diagrams](sequence-diagram/README.md): Application submission & ≥50% skill-gap verification (Thesis Figure 3.8).
- [Dependencies](application-dependencies.md): In-repo `lib/` and module dependencies.
- [Configurations](application-configs.md): Eligibility threshold configuration (`0.50`).
- [Review](review/README.md): All 4 concerns resolved (`2 High`, `2 Medium`, `0 Low`).
- [History](application-history.json): Implementation log.
