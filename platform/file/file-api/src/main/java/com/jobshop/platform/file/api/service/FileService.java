package com.jobshop.platform.file.api.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;

import java.util.List;

public interface FileService {
    UploadFileVTO uploadFile(FileInfo fileInfo, Integer domainId, AppLanguages language);
    FileInfo downloadFile(String fid, AppLanguages language);
    void updateFileUsage(Integer domainId, String entityId, List<String> fids);
    FileVTO getFileByFID(String fid);
    void deleteByFid(String fid);
    void cleanUpOrphanFiles();
    void deleteAllByFids(List<String> fids);
}
