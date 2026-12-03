# 01. [Pending] Non-terminated Java Stream `.filter()` drops all job skill names

- **Severity:** High | **Confidence:** High
- **Target:** [`companyAdminRestController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/companyAdministrator/controller/companyAdminRestController.java#L137)
- **Current implementation:**
  ```java
  jobSkillDTO.stream().filter(skillJob -> skillsName.add(skillJob.getSkillName()));
  dtosJ.setSkillsName(skillsName);
  ```
- **Issue:** Because `.filter(...)` is an intermediate Stream operation with no terminal operation (`.forEach(...)` or `.map(...).toList()`), the lambda never executes and `skillsName` is always empty.
- **Recommendation:** Replace with `jobSkillDTO.stream().map(jobSkillModelDTO::getSkillName).toList()`.
