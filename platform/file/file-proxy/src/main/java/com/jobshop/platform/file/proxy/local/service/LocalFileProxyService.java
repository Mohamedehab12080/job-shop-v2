package com.jobshop.platform.file.proxy.local.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.service.FileService;
import com.jobshop.platform.file.model.config.FileVariables;
import com.jobshop.platform.file.model.generated.FileVTO;
import com.jobshop.platform.file.model.generated.UploadFileVTO;
import com.jobshop.platform.file.model.helpers.FileInfo;
import com.jobshop.platform.file.proxy.service.FileMgtProxyService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service(FileVariables.LOCAL_PROXY_SERVICE_BEAN_NAME)
@Primary
@LogClass
@RequiredArgsConstructor
public class LocalFileProxyService implements FileMgtProxyService {

    private final FileService fileService;

    @Override
    public UploadFileVTO uploadFile(Integer domainId, FileInfo file, AppLanguages language) {
        return fileService.uploadFile(file, domainId, language);
    }

    @Override
    public FileInfo downloadFile(String fid, AppLanguages language) {
        return fileService.downloadFile(fid, language);
    }

    @Override
    public FileVTO getFileByFID(String fid) {
        return fileService.getFileByFID(fid);
    }

    @Override
    public void updateFileUsage(Integer domainId, String entityId, List<String> fids) {
        fileService.updateFileUsage(domainId, entityId, fids);
    }

    @Override
    public void deleteAllByFids(List<String> fids) {
        fileService.deleteAllByFids(fids);
    }
}
