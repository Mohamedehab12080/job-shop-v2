package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerCvRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerCvSearchFilter;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerCvJPARepository;
import com.jobshop.platform.jobseeker.repository.query.JobSeekerCvQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class JobSeekerCvRepositoryImpl implements JobSeekerCvRepository {

    private final JobSeekerCvJPARepository jpaRepository;
    private final JobSeekerCvQueryBuilder queryBuilder;

    @Override
    public JobSeekerCv insert(JobSeekerCv cv) {
        return jpaRepository.save(cv);
    }

    @Override
    public JobSeekerCv update(JobSeekerCv cv) {
        return jpaRepository.save(cv);
    }

    @Override
    public Optional<JobSeekerCv> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerCvSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<JobSeekerCv> selectActiveByJobSeekerId(Long jobSeekerId) {
        if (jobSeekerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(JobSeekerCvSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<JobSeekerCv> selectAllByFilters(JobSeekerCvSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobSeekerCvSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobSeekerCvSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobSeekerCvSearchFilter());
    }
}
