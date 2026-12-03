package com.jobshop.platform.file.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.service.FileDomainConfigService;
import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.enums.FileErrors;
import com.jobshop.platform.file.model.helpers.FileInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

import static com.jobshop.lib.service.context.model.enums.ServiceContextErrors.DOMAIN_NOT_FOUND;

@Service
@LogClass
@RequiredArgsConstructor
public class FileDomainConfigServiceImpl implements FileDomainConfigService {

    @Override
    public void validateFile(FlDomainConfig domain, FileInfo fileInfo) {
        if (domain == null || fileInfo == null) {
            throw new BusinessException(DOMAIN_NOT_FOUND);
        }
        String ext = fileInfo.getExtension() != null
                ? fileInfo.getExtension().trim().toLowerCase(Locale.ROOT)
                : "";
        if (ext.isEmpty() || !domain.getAllowedExtensionsSet().contains(ext)) {
            throw new BusinessException(FileErrors.NOT_ALLOWED_EXTENSION);
        }
        long maxSize = domain.getMaxSize() != null ? domain.getMaxSize() : 0L;
        if (fileInfo.getSize() <= 0 || fileInfo.getSize() > maxSize) {
            throw new BusinessException(FileErrors.EXCEED_MAX_SIZE);
        }
    }
}
