# Application module — Entities

[`Application.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Application/Application.java) extends `baseEntity<Long>` and associates `jobSeeker`, `Post`, `applicationQualification`, and `applicationSkill`. Target entity adds `@Enumerated(EnumType.STRING) ApplicationStatus status` and `BigDecimal matchPercentage` snapshot at submission time.
