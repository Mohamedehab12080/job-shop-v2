# 01. [Pending] Inverted role check in `findPostById` and missing post ownership checks

- **Severity:** High | **Confidence:** High
- **Target:** [`postCotroller.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/controller/postCotroller.java#L130-L166)
- **Issue:**
  1. Line 130 checks `if (!user.getUserType().equals(Role.jobSeeker))` to run `getPostByIdAndMatchJobSeekerWithPost(...)`—meaning Employers/Admins enter the Job Seeker skill-matching path while Job Seekers get an unmatched DTO!
  2. `companyDeletePost/{postId}` (line 158) only checks `!user.getUserType().equals(Role.jobSeeker)`, allowing any Employer or Company Admin to delete posts belonging to any other company.
- **Recommendation:** Fix role check to `Role.JOB_SEEKER` (move matching enrichment to `matching` module) and enforce post ownership (`post.companyId == caller.companyId`) in `PostServiceImpl`.
