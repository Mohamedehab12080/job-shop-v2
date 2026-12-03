# Frontend Phase 3 — Seeker CVs (`platform/file`), Hybrid AI Studio, Eligibility Gate & Notification Inbox

In **Frontend Phase 3**, we completed the candidate and hiring workflows end-to-end, retired every remaining legacy UI/Redux file and unused dependency, hardened runtime resilience with `ErrorBoundary`, and verified all automated suites and production builds cleanly.

---

## End-to-End Sequence Diagram — Eligibility-Gated Apply & Snapshot Review

```mermaid
sequenceDiagram
    autonumber
    actor Seeker as Job Seeker
    participant UI as React UI (job_shop_front_end)
    participant File as /api/v1/files (2403/2601)
    participant Match as /api/v1/matching &amp; /applications
    actor Employer as Employer / Company Admin

    Seeker->>UI: Upload CV (.pdf/.docx <= 15 MB)
    UI->>File: POST /api/v1/files/domains/2403/upload (multipart)
    File-->>UI: { fid } -> link via POST /api/v1/job-seekers/me/cvs

    Seeker->>UI: Open Post Detail (/posts/:postId)
    UI->>Match: GET /api/v1/posts/{postId}/applications/eligibility
    Match-->>UI: { eligible, matchPercentage, matchedSkills, remainedSkills }

    alt eligible == true (>= 50%)
        Seeker->>UI: Select CV &amp; Submit Application
        UI->>Match: POST /api/v1/posts/{postId}/applications
        Match-->>Employer: Ranked list + Domain-2601 snapshot CV FID
        Employer->>UI: Download CV Snapshot &amp; Accept / Reject
        UI->>Match: PATCH /api/v1/applications/{id}/{accept,reject}
    else eligible == false (< 50%)
        UI-->>Seeker: Display compatibility gap &amp; disable submit
    end
```

---

## Key Capabilities & Final Polish Delivered

1. **Job Seeker Workspace (`/seeker/profile`):**
   - Profile & social links editor (`LinkedIn`, `GitHub`, `Portfolio`), interactive Skills & Qualifications proficiency matrix, and disk-backed CV Inventory (`domainId=2403` multipart upload, `fileApi.triggerBrowserDownload` authenticated blob download, and delete).
2. **Dual-Mode Feed, Search & 3NF Post Composer (`/`, `/posts/search`, `/posts/:postId`):**
   - Seekers land on their compatibility-ranked **Matched Feed** (`GET /api/v1/matching/feed`) showing match ratio badges and skill gaps; all roles can filter via 3NF search (`POST /api/v1/posts/search`).
   - Company Admins & Employers publish/edit posts via `PostComposerDialog` with Company Field -> Job Template prefill and banner upload (`domainId=2501`).
3. **Eligibility-Gated Applications (`/posts/:postId`, `/applications`):**
   - Live compatibility pre-check before submission (`>=50%` gate), CV snapshot attachment, candidate status tracking (`PENDING` / `ACCEPTED` / `REJECTED`), withdrawal (`ConfirmDialog`), and Employer ranked candidate review.
4. **Hybrid AI Career Studio & Notification Inbox (`/recommendations`, `/notifications`):**
   - Interactive skill chips + `topK`/`threshold` sliders calling `POST /api/v1/matching/recommendations`, rendering Random Forest predicted titles (`rfPredictedTitles`), `CareerRecommendationVTO` confidence metrics, skill gaps, and live matched posts.
   - Real-time notification inbox (`All` / `Unread Only`, mark read, mark all read, deep navigation via `targetUrl`) + top-level React `ErrorBoundary` + full legacy UI/Redux retirement (`233.48 kB` gzipped JS, **0 build warnings**).

---

## Ready-to-Post LinkedIn Copy

> **Frontend Modernization — Phase 3: AI Career Studio, Disk-Backed CVs & Eligibility-Gated Recruitment**
>
> Wrapping up `job_shop_front_end` with the highest-impact candidate and recruiter workflows:
>
> ✅ **Disk-Backed File Pipeline (`platform/file`):** Removed public Cloudinary uploads completely. CVs (`.pdf`/`.doc`/`.docx`), avatars, and post banners now upload via domain-partitioned multipart endpoints and download through authenticated Blob streams.
> ✅ **Pre-Apply Compatibility Check (`>= 50%` Gate):** Before applying, candidates immediately see their exact match percentage, matched skills, and missing requirements — preventing blind applications and showing actionable learning targets.
> ✅ **Hybrid AI Recommendation Studio (`/recommendations`):** Interactive skill explorer combining TF-IDF similarity and Random Forest career classification with tunable `topK` &amp; threshold sliders plus automatic fallback indication.
> ✅ **Ranked Applicant Review & In-App Inbox (`/notifications`):** Employers review candidates sorted by match score, download immutable snapshot CVs, and trigger async acceptance/rejection notifications visible in real time.
>
> Clean build (`233.48 kB` gzipped JS, 0 warnings) and **9/9** Jest + React Testing Library suites (**16/16 tests**) green!
>
> `#ReactJS #HybridAI #CareerTech #SystemDesign #Jest #TestingLibrary #WebDevelopment`
