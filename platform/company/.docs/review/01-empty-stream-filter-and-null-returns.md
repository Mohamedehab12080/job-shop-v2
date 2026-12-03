# 01. [Resolved] Non-terminated Java Stream `.filter()` drops all job skill names

- **Severity:** High | **Confidence:** High
- **Target:** [`companyAdminRestController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/companyAdministrator/controller/companyAdminRestController.java#L137)
- **Legacy implementation:**
  ```java
  jobSkillDTO.stream().filter(skillJob -> skillsName.add(skillJob.getSkillName()));
  dtosJ.setSkillsName(skillsName);
  ```
- **Issue:** Because `.filter(...)` is an intermediate Stream operation with no terminal operation (`.forEach(...)` or `.map(...).toList()`), the lambda never executes and `skillsName` is always empty.
- **Resolution:** Fixed in [`CompanyFieldServiceImpl.java`](../../company-core/src/main/java/com/jobshop/platform/company/core/service/CompanyFieldServiceImpl.java) where `skillNames` are mapped cleanly with terminal `.toList()`, verified by unit and MockMvc integration tests (`CompanyModuleIntegrationTest`, `CompanyServiceUnitTest`).
