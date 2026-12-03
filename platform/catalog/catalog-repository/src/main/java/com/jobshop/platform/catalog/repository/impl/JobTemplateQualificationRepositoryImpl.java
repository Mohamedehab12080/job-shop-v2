package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.catalog.api.repository.JobTemplateQualificationRepository;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import com.jobshop.platform.catalog.model.filter.JobTemplateQualificationSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.JobTemplateQualificationJPARepository;
import com.jobshop.platform.catalog.repository.query.JobTemplateQualificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class JobTemplateQualificationRepositoryImpl implements JobTemplateQualificationRepository {

    private final JobTemplateQualificationJPARepository jpaRepository;
    private final JobTemplateQualificationQueryBuilder queryBuilder;

    @Override
    @Transactional
    public List<JobTemplateQualification> replaceForJobTemplate(Long jobTemplateId, List<JobTemplateQualification> mappings) {
        if (jobTemplateId != null) {
            List<JobTemplateQualification> existing = findByJobTemplateId(jobTemplateId);
            if (!existing.isEmpty()) {
                jpaRepository.deleteAll(existing);
                jpaRepository.flush();
            }
        }
        if (mappings == null || mappings.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(mappings);
    }

    @Override
    public List<JobTemplateQualification> findByJobTemplateId(Long jobTemplateId) {
        if (jobTemplateId == null) {
            return Collections.emptyList();
        }
        return queryBuilder.selectAllByFilters(JobTemplateQualificationSearchFilter.builder()
                .jobTemplateId(jobTemplateId)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<JobTemplateQualification> findByJobTemplateIds(Collection<Long> jobTemplateIds) {
        if (jobTemplateIds == null || jobTemplateIds.isEmpty()) {
            return Collections.emptyList();
        }
        return queryBuilder.selectAllByFilters(JobTemplateQualificationSearchFilter.builder()
                .jobTemplateIds(jobTemplateIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<JobTemplateQualification> selectAllByFilters(JobTemplateQualificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobTemplateQualificationSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobTemplateQualificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobTemplateQualificationSearchFilter());
    }
}
