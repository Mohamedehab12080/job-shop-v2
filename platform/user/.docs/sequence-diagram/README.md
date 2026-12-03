# User module — Sequence Diagrams

## 1. Signup, Signin & Password Reset Flows (`AuthControllerImpl`)

```mermaid
sequenceDiagram
    actor Client as Client / React SPA
    participant Auth as AuthControllerImpl
    participant Svc as AuthServiceImpl
    participant Repo as UserRepository / TokenRepos
    participant RoleRepo as RoleRepository
    participant Loc as LocationServiceImpl
    participant JWT as JWTServiceImpl (lib/security)
    participant Broker as MQClientService (Artemis)

    Client->>Auth: POST /api/v1/auth/job-seekers/signup (SignupJobSeekerRequest)
    Auth->>Svc: signupJobSeeker(req)
    Svc->>Repo: existsByEmail(normalizedEmail)
    alt Email exists
        Svc-->>Client: 409 USER-0002 (EMAIL_ALREADY_REGISTERED)
    else New Email
        Svc->>Loc: ensureLocationExists(address)
        Svc->>RoleRepo: selectById(role.getRoleId()) & selectScopeIdsByRoleId(...)
        Svc->>Repo: save(User + verification token)
        Svc->>JWT: generateToken(sub, userId, roles, scopes, SESSION)
        Svc->>Broker: sendTransactionalMessage(USER_REGISTERED 210101)
        Auth-->>Client: 201 Created AuthResponseVTO(token, scopes, user)
    end

    Client->>Auth: POST /api/v1/auth/signin (email, password)
    Auth->>Svc: signin(req)
    Svc->>Repo: selectByEmail(normalizedEmail)
    Svc->>Svc: verify BCrypt password & isEnabled & !isDeleted
    Auth-->>Client: 200 OK AuthResponseVTO (or 401 AUTH-0001 / 403 AUTH-0003)

    Client->>Auth: POST /api/v1/auth/password-reset/requests (email)
    Auth->>Svc: requestPasswordReset(req)
    Svc->>Repo: save PasswordResetToken (1h TTL)
    Svc->>Broker: sendTransactionalMessage(PASSWORD_RESET_REQUESTED 210201)
    Auth-->>Client: 202 Accepted

    Client->>Auth: POST /api/v1/auth/password-reset/confirm (token, newPassword)
    Auth->>Svc: confirmPasswordReset(req)
    Svc->>Repo: validate unexpired unused token -> update passwordHash -> mark usedOn
    Auth-->>Client: 200 StatusResponseVTO
```

## 2. Profile, Contacts Deduplication & Follow Graph (`UserControllerImpl` & `UserAccountServiceImpl`)

```mermaid
sequenceDiagram
    actor Caller as Authenticated User
    participant Ctrl as UserControllerImpl
    participant Svc as UserServiceImpl
    participant FollowRepo as FollowRepository

    Caller->>Ctrl: PUT /api/v1/users/me/contacts (contacts[])
    Ctrl->>Svc: updateOwnContacts(contacts)
    Svc->>Svc: trim + deduplicate preserving order & update User once
    Ctrl-->>Caller: 200 UserProfileVTO

    Caller->>Ctrl: POST /api/v1/users/{targetUserId}/follow
    Ctrl->>Svc: toggleFollow(targetUserId)
    alt callerUserId == targetUserId
        Svc-->>Caller: 400 FOLLOW-0001 (CANNOT_FOLLOW_SELF)
    else Valid target
        Svc->>FollowRepo: findByFollowerAndFollowing(caller, target) -> delete or insert
        Ctrl-->>Caller: 200 FollowToggleVTO(following=true|false, followersCount)
    end
```
