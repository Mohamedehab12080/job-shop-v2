# User module â€” Configurations

Module prefix: `jobshop.platform.user` (target externalized file: `jobshop/config/<profile>/module/user.properties`).

### 1. `jobshop.platform.user.jwt.secret`
- **Type:** `String` (Base64 >= 256-bit HMAC key) | **Mandatory:** Yes | **Default:** None (`${JWT_SECRET}`)
- **Legacy state:** Hardcoded in `../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/JwtConstant.java` (retired in Phase 6).

### 2. `jobshop.platform.user.jwt.session-expiration-ms`
- **Type:** `long` | **Mandatory:** No | **Default:** `86400000` (24 hours)
- **Legacy state:** Hardcoded in `../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/jwtProvider.java#L24` (retired in Phase 6).

### 3. `jobshop.platform.user.jwt.reset-expiration-ms`
- **Type:** `long` | **Mandatory:** No | **Default:** `3600000` (1 hour)
- **Legacy state:** Hardcoded in `../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/security/jwtProvider.java#L35` (retired in Phase 6).

### 4. `jobshop.platform.user.frontend-base-url`
- **Type:** `String` | **Mandatory:** Yes | **Default:** `http://localhost:3000` (`${FRONTEND_BASE_URL}`)
- **Legacy state:** Hardcoded `"http://localhost:3000"` in `authController.java` and `userRegistrationSecurityConfig.java`.
