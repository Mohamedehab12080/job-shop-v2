# User module (`21`)

Identity, stateless JWT authentication, password reset, email verification, follow social graph, and location lookups. Hosted by `jobshop/jobshop-app`.

- **Module Prefix:** `21` | **Target Table Prefix:** `usr_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/`, `User/`, `location/`, `response/`, `Validators/`

## Contents

- [APIs](api/README.md): Auth, user search/profile, follow graph, and location endpoints (current + target).
- [Database](database/user-sql-structure.md): Current & target SQL tables and [entities](database/user-entity.md).
- [Domains & Errors](domain/README.md): `USER` (`2101`), `AUTH` (`2102`), `FOLLOW` (`2103`), `LOCATION` (`2104`).
- [Sequence Diagrams](sequence-diagram/README.md): Signup, JWT login, password reset, and follow flows.
- [Dependencies](user-dependencies.md): In-repo `lib/` and third-party libraries.
- [Configurations](user-configs.md): Security, JWT, and reset TTL settings.
- [Review](review/README.md): 7 open concerns (`3 High`, `3 Medium`, `1 Low`).
- [History](user-history.json): Scan log.
