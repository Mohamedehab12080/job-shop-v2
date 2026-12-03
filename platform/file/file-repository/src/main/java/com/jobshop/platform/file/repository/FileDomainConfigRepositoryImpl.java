package com.jobshop.platform.file.repository;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.repository.FileDomainConfigRepository;
import com.jobshop.platform.file.model.entity.FlDomainConfig;
import com.jobshop.platform.file.model.filter.FileDomainConfigSearchFilter;
import com.jobshop.platform.file.repository.jpa.FileDomainConfigJPARepository;
import com.jobshop.platform.file.repository.query.FileDomainConfigQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class FileDomainConfigRepositoryImpl implements FileDomainConfigRepository {

    private final FileDomainConfigJPARepository jpaRepository;
    private final FileDomainConfigQueryBuilder queryBuilder;

    @Override
    public Optional<FlDomainConfig> selectById(Integer domainId) {
        return jpaRepository.findById(domainId);
    }

    @Override
    public List<FlDomainConfig> selectAllByFilters(FileDomainConfigSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new FileDomainConfigSearchFilter());
    }

    @Override
    public long countAllByFilters(FileDomainConfigSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new FileDomainConfigSearchFilter());
    }
}
