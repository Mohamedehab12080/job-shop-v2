package com.jobshop.platform.file.api.service;

import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.helpers.FileInfo;

public interface FileDomainConfigService {
    void validateFile(FlDomainConfig domain, FileInfo fileInfo);
}
