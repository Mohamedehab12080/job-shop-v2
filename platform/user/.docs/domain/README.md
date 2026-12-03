# User module — Domains, Events & Errors

- **Module Prefix:** `21` *(shifted from `20` to avoid colliding with `lib/rest` prefix `20`)*

## 1. Domains

| ID | Enum Constant | Destination |
|---|---|---|
| `2101` | `USER` | `jobshop.platform.user.user` |
| `2102` | `AUTH` | `jobshop.platform.user.auth` |
| `2103` | `FOLLOW` | `jobshop.platform.user.follow` |
| `2104` | `LOCATION` | `jobshop.platform.user.location` |

## 2. Events (`sc_event`)

| ID | Event Constant | Domain | Payload |
|---|---|---|---|
| `210101` | `USER_REGISTERED` | `USER` | `UserRegisteredEventData(userId, email, userName, role, verificationToken)` |
| `210201` | `PASSWORD_RESET_REQUESTED` | `AUTH` | `PasswordResetEventData(userId, email, userName, resetUrl)` |

```mermaid
classDiagram
    class UserRegisteredEventData {
        +Long userId
        +String email
        +String userName
        +String role
    }
    class PasswordResetEventData {
        +Long userId
        +String email
        +String resetToken
        +Instant expiresAt
    }
```

## 3. Target Error Codes (`Errors`)

- `USER-0001` (`404`): User not found.
- `USER-0002` (`409`): Email already registered.
- `AUTH-0001` (`401`): Invalid credentials (token errors handled by `lib/security` as `JWT_TOKEN-0005` / `JWT_TOKEN-0006`).
- `AUTH-0002` (`400`): Invalid or expired password-reset token.
- `FOLLOW-0001` (`400`): User cannot follow themselves.
