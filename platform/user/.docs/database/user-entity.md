# User module â€” Entities

- **Current root class:** `../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/User/model/User.java` (retired in Phase 6) (`@Inheritance(strategy = InheritanceType.JOINED)`), specialized by `jobSeeker`, `Employer`, and `companyAdministrator`.
- **Supporting entities:** `../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/User/userProfile/follow/Follow.java` (retired in Phase 6), `location`, `verificationToken`, `passwordResetToken`, embedded `varification` (typo).

## Entity Notes & Target Refactors

1. `User` does not extend `baseEntity` while `Follow` and `location` do; target `User` extends `BaseEntity` cleanly.
2. `User.role` lacks `@Enumerated(EnumType.STRING)` and duplicates `userType`; target consolidates into a single `UserRole role` persisted as `STRING`.
3. `User.followers` / `User.followings` `@ManyToMany` lists duplicate `Follow`; target uses `usr_follow` exclusively with a unique constraint `(follower_id, following_id)`.

```mermaid
classDiagram
    class BaseEntity {
        +Long id
        +LocalDateTime createdOn
        +Long createdBy
        +LocalDateTime lastModifiedOn
        +Long lastModifiedBy
    }
    class User {
        +String userName
        +String email
        +String password
        +UserRole role
        +boolean enabled
        +String address
    }
    class Follow {
        +User follower
        +User following
    }
    BaseEntity <|-- User
    BaseEntity <|-- Follow
    User "1" --> "*" Follow : follower/following
```
