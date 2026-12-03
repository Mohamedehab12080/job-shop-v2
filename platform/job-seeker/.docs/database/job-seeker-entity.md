# Job Seeker module — Entities

Current root entity [`jobSeeker.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/jobSeeker.java) extends `User` via `JOINED` inheritance and owns `jobSeekerSkill`, `jobSeekerQualification`, `CVFile`, and `jobSeekerCVFile`. Target entity `JobSeeker` stays decoupled from `Application` and `Post` matching logic.
