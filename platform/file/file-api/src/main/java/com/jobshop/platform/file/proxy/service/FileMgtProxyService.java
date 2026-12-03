package com.jobshop.platform.file.proxy.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;

import java.util.List;

public interface FileMgtProxyService {
    UploadFileVTO uploadFile(Integer domainId, FileInfo file, AppLanguages language);
    FileInfo downloadFile(String fid, AppLanguages language);
    FileVTO getFileByFID(String fid);
    void updateFileUsage(Integer domainId, String entityId, List<String> fids);
    void deleteAllByFids(List<String> fids);
}
