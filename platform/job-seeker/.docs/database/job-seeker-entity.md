# Job Seeker module â€” Entities

Current root entity `../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/jobSeeker.java` (retired in Phase 6) extends `User` via `JOINED` inheritance and owns `jobSeekerSkill`, `jobSeekerQualification`, `CVFile`, and `jobSeekerCVFile`. Target entity `JobSeeker` stays decoupled from `Application` and `Post` matching logic.
