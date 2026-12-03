# 01. [Resolved in application-core] Mutable per-request state on singleton `applicationServiceImpl`

- **Severity:** High | **Confidence:** High
- **Legacy target:** [`applicationServiceImpl.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Application/service/applicationServiceImpl.java#L32-L42)
- **Issue:** Legacy `applicationServiceImpl` stored `remainedSkills` and `remainedQualifications` as public mutable fields on a singleton bean, causing cross-request race conditions during concurrent `/apply` requests.
- **Resolution:** [`ApplicationServiceImpl`](../../application-core/src/main/java/com/jobshop/platform/application/core/service/ApplicationServiceImpl.java) is strictly stateless (constructor-injected final dependencies only) and delegates per-request skill/qualification gap calculation to local immutable `MatchEvaluation` DTOs returned by `MatchingService`.
