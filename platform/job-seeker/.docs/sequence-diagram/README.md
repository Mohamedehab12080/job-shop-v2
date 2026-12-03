# Job Seeker module — Sequence Diagrams

## 1. Profile Update, Skills/Qualifications Upsert & Unified CV Management

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (ROLE_JOB_SEEKER)
    participant ProfCtrl as JobSeekerProfileControllerImpl
    participant InvCtrl as JobSeekerInventoryControllerImpl
    participant ProfSvc as JobSeekerProfileServiceImpl
    participant InvSvc as JobSeekerInventoryServiceImpl
    participant CvSvc as JobSeekerCvServiceImpl
    participant UsrSvc as UserAccountService (user-api)
    participant CatSvc as Catalog Skill/QualificationService

    Seeker->>ProfCtrl: PUT /api/v1/job-seekers/me (UpdateJobSeekerProfileRequest)
    ProfCtrl->>ProfSvc: updateMyProfile(req) (@Secured 240001)
    ProfSvc->>ProfSvc: getOrCreateCurrentJobSeeker()
    ProfSvc->>UsrSvc: updateUserAccount(userId, userName, address, null, contacts)
    ProfSvc->>ProfSvc: update JobSeeker + JobSeekerProfile
    ProfCtrl-->>Seeker: 200 OK JobSeekerProfileVTO

    Seeker->>InvCtrl: PUT /api/v1/job-seekers/me/skills-qualifications
    InvCtrl->>InvSvc: saveMySkillsAndQualifications(req) (@Secured 240002)
    InvSvc->>CatSvc: getSkillsValidated & getQualificationsValidated
    InvSvc->>InvSvc: upsert / reactivate entries without UK collisions
    InvCtrl-->>Seeker: 200 OK JobSeekerInventoryVTO

    Seeker->>ProfCtrl: POST /api/v1/job-seekers/me/cvs (UploadCvRequest Base64)
    ProfCtrl->>CvSvc: uploadMyCv(req) (@Secured 240001)
    CvSvc->>CvSvc: validate & decode Base64 -> save JobSeekerCv
    ProfCtrl-->>Seeker: 201 Created JobSeekerCvVTO
```

## 2. Cross-Seeker Ownership Enforcement (`403 JOB_SEEKER_SKILL-0002`)

```mermaid
sequenceDiagram
    actor OtherSeeker as Other Job Seeker (Non-Owner)
    participant Ctrl as JobSeekerInventoryControllerImpl / ProfileControllerImpl
    participant Svc as JobSeekerInventoryServiceImpl / CvServiceImpl

    OtherSeeker->>Ctrl: DELETE /api/v1/job-seekers/me/skills/{skillEntryId}
    Ctrl->>Svc: deleteMySkill(skillEntryId)
    Svc->>Svc: resolve caller JobSeeker via JWT & load SkillEntry
    alt entry.jobSeeker.id != caller.id
        Svc-->>OtherSeeker: 403 Forbidden (JOB_SEEKER_SKILL-0002 SEEKER_OWNERSHIP_DENIED)
    else Caller is owner
        Svc->>Svc: softDelete entry
        Ctrl-->>OtherSeeker: 200 JobSeekerStatusVTO(status=true)
    end
```
