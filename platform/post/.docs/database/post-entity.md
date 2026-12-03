# Post module â€” Entities

`../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/Post.java` (retired in Phase 6) extends `baseEntity<Long>` and links to `companyProfile` (`LAZY`), `Employer` (`EAGER`), `postField` (`@OneToOne`), and `List<Application>`. Target `Post` entity keeps clean LAZY relations and uses explicit DTO projections for counts.
