package com.jobshop.platform.file.api.repository;

import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.filter.FileDomainConfigSearchFilter;

import java.util.List;
import java.util.Optional;

public interface FileDomainConfigRepository {
    Optional<FlDomainConfig> selectById(Integer domainId);
    List<FlDomainConfig> selectAllByFilters(FileDomainConfigSearchFilter filter);
    long countAllByFilters(FileDomainConfigSearchFilter filter);
}
