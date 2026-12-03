# 01. [Pending] Mutable per-request state on singleton `applicationServiceImpl`

- **Severity:** High | **Confidence:** High
- **Target:** [`applicationServiceImpl.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Application/service/applicationServiceImpl.java#L32-L42)
- **Issue:** `applicationServiceImpl` declares `public List<String> remainedSkills`, `public List<String> remainedQualifications`, and `public applicationReturnedSkillsAndQualifications` as instance fields on a Spring singleton bean. Concurrent `/apply` calls overwrite one another's skill-gap results.
- **Recommendation:** Remove all mutable instance fields from `ApplicationServiceImpl` and construct local immutable DTOs per call.
