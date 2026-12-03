# File Management Sequence Diagrams

## 1. Upload, Version, and Proxy Usage Linking (Job Seeker CV & Application Snapshot)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker
    participant CvSvc as JobSeekerCvServiceImpl
    participant FileProxy as FileMgtProxyService (Local/Rest)
    participant FileSvc as FileServiceImpl
    participant IdGen as FileIdGeneratorServiceImpl
    participant Disk as StorageServiceImpl
    participant AppSvc as ApplicationServiceImpl

    Seeker->>CvSvc: POST /api/v1/job-seekers/me/cvs (fid or contentBase64)
    CvSvc->>FileProxy: uploadFile(domainId=2403, FileInfo, EN)
    FileProxy->>FileSvc: uploadFile(...)
    FileSvc->>FileSvc: domainService.validateFile(allowedExt, maxSize)
    FileSvc->>IdGen: generate(2403) -> 2403yyMMdd00001001
    FileSvc->>Disk: write(root/cvs, JSCV-2403...001.pdf, bytes)
    FileSvc-->>CvSvc: UploadFileVTO(fid=15-digit)
    CvSvc->>CvSvc: insert js_job_seeker_cv (file_fid=fid, no DB BLOB)
    CvSvc->>FileProxy: updateFileUsage(2403, "JOB_SEEKER_CV_" + cvId, [fid])

    Seeker->>AppSvc: POST /api/v1/posts/{postId}/applications
    AppSvc->>FileProxy: downloadFile(sourceCv.fileFid)
    AppSvc->>FileProxy: uploadFile(domainId=2601, snapshotFileInfo)
    AppSvc->>FileProxy: updateFileUsage(2601, "APPLICATION_CV_" + appId, [snapshotFid])
    AppSvc->>AppSvc: insert app_application_cv (file_fid=snapshotFid)
```
