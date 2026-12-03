# Matching module — Configurations

Module prefix: `jobshop.platform.matching`

### 1. `jobshop.platform.matching.ai.base-url`
- **Type:** `String` | **Mandatory:** Yes | **Default:** `http://localhost:5000` (`${AI_SERVICE_BASE_URL}`)
- **Legacy state:** Hardcoded `"http://localhost:5000/match-skills"` in [`jobSeekerService.java`](../../../src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/service/jobSeekerService.java#L996).

### 2. `jobshop.platform.matching.ai.timeout-ms`
- **Type:** `int` | **Mandatory:** No | **Default:** `5000`
- **Description:** Connect/read timeout for `ai-matching-adapter` HTTP calls so JVM threads do not block indefinitely (Thesis §6.4).
