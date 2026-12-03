# 02. [Pending] `private` controller handler methods and `LocalDateTime.parse` date filter bug

- **Severity:** High | **Confidence:** High
- **Targets:** [`postCotroller.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/controller/postCotroller.java#L192-L255), [`postSpecification.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/Specifications/postSpecification.java#L48-L51)
- **Issue:**
  1. `deleteApplicationByApplicationId`, `acceptApplication`, and `rejectApplication` are declared `private` inside `postCotroller`, violating Spring MVC controller visibility conventions and interfering with AOP/proxy interception (`@PreAuthorize`, `@Transactional`).
  2. `postSpecification` parses a date-only string (`"yyyy-MM-dd"`) using `LocalDateTime.parse(...)`, which fails at runtime with `DateTimeParseException`.
- **Recommendation:** Move application endpoints to `ApplicationControllerImpl` as `public` methods, and parse `createdDate` with `LocalDate.parse(...)`.
