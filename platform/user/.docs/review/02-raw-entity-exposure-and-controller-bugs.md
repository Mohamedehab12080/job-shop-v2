# 02. [Pending] Raw User entity exposure and double-update / HTTP 200 conflict bugs

- **Severity:** High | **Confidence:** High
- **Targets:** [`realUserController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/User/realUserController.java#L103-L120), [`authController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/controllers/authController.java#L107-L112), [`userController.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/controllers/userController.java#L133-L135)
- **Issue:** `realUserController` returns raw `User` entities (exposing `password` hashes); `authController` returns `HTTP 200` on duplicate email; `userController.updateContactsForUser` invokes `userServiceI.updateUSer(...)` twice per request.
- **Recommendation:** Retire `realUserController`, map all responses to `UserVTO` via MapStruct, throw `BusinessException(USER_EMAIL_EXISTS)` (`409`), and store the single update result in a local variable.
