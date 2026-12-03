# Post module — SQL structure & Entities

- **Current tables (`database/jobShop.sql`):** `post`, `post_field`
- **Target table prefix:** `pst_` (`pst_post`, `pst_post_field`, `pst_post_skill`, `pst_post_qualification`)
- **Current entities:** [`Post.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/Post.java), [`postField.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Post/postField/postField.java), `socialPost`.
- **Target refactors:** Fix typo `jobRequirments` -> `jobRequirements`, normalize `post_field.skills` / `qualifications` string lists into 3NF `pst_post_skill` / `pst_post_qualification`, remove `FetchType.EAGER` on `Post.employer` and `@Formula` `applicationCount` N+1 subquery.

```mermaid
erDiagram
    PST_POST ||--|| PST_POST_FIELD : "scoped_to"
    PST_POST ||--o{ PST_POST_SKILL : "requires"
    PST_POST ||--o{ PST_POST_QUALIFICATION : "requires"
```
