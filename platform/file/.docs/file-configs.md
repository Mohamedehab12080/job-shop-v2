# File Management Module Configurations

| Property | Default | Description |
|---|---|---|
| `com.jobshop.platform.file.root-base-url` | `${java.io.tmpdir}/jobshop-files` | Base filesystem root where domain subdirectories (`cvs`, `applications`, `users`, `companies`, `posts`, `general`) are stored. |
| `com.jobshop.platform.file.file-cleanup-scheduler-interval-in-min` | `15` | Fixed-rate interval (minutes) and age threshold used by `FileEntityIdCleanupScheduler` to remove unlinked (`entity_id IS NULL`) orphan files. |
