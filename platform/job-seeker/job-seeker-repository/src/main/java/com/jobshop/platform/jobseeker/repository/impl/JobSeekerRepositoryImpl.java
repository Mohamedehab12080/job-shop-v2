package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSearchFilter;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerJPARepository;
import com.jobshop.platform.jobseeker.repository.query.JobSeekerQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class JobSeekerRepositoryImpl implements JobSeekerRepository {

    private final JobSeekerJPARepository jpaRepository;
    private final JobSeekerQueryBuilder queryBuilder;

    @Override
    public JobSeeker insert(JobSeeker jobSeeker) {
        return jpaRepository.save(jobSeeker);
    }

    @Override
    public JobSeeker update(JobSeeker jobSeeker) {
        return jpaRepository.save(jobSeeker);
    }

    @Override
    public Optional<JobSeeker> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public Optional<JobSeeker> selectByUserId(Long userId) {
        if (userId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerSearchFilter.builder()
                        .userId(userId)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<JobSeeker> selectAllByFilters(JobSeekerSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobSeekerSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobSeekerSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobSeekerSearchFilter());
    }
}
