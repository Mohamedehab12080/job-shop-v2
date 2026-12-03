# 01. [Pending] Hardcoded JWT key, missing authorities claim, and unguarded Bearer slicing

- **Severity:** High | **Confidence:** High
- **Targets:** [`JwtConstant.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/JwtConstant.java#L5), [`jwtProvider.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/jwtProvider.java#L20-L57), [`JwtTokenValidator.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/JwtTokenValidator.java#L35-L56)
- **Issue:** `JwtConstant.SECRET_KEY` is hardcoded in Java source. `jwtProvider.generateToken` omits `authorities`, so `JwtTokenValidator` evaluates `String.valueOf(claims.get("authorities"))` to `"null"` and calls `jwt.substring(7)` without checking `"Bearer "`.
- **Recommendation:** Externalize `JWT_SECRET`, emit `roles` & `scopes` claims in `JwtProvider`, validate `"Bearer "` prefix cleanly, and enforce `purpose=PASSWORD_RESET` on reset tokens.
