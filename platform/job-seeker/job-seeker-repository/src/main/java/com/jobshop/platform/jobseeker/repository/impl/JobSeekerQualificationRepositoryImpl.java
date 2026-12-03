package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.jobseeker.api.repository.JobSeekerQualificationRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerQualificationSearchFilter;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerQualificationJPARepository;
import com.jobshop.platform.jobseeker.repository.query.JobSeekerQualificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class JobSeekerQualificationRepositoryImpl implements JobSeekerQualificationRepository {

    private final JobSeekerQualificationJPARepository jpaRepository;
    private final JobSeekerQualificationQueryBuilder queryBuilder;

    @Override
    public JobSeekerQualification insert(JobSeekerQualification qualification) {
        return jpaRepository.save(qualification);
    }

    @Override
    public JobSeekerQualification update(JobSeekerQualification qualification) {
        return jpaRepository.save(qualification);
    }

    @Override
    public Optional<JobSeekerQualification> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerQualificationSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public Optional<JobSeekerQualification> selectByJobSeekerIdAndQualificationId(Long jobSeekerId, Long qualificationId) {
        if (jobSeekerId == null || qualificationId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerQualificationSearchFilter.builder()
                        .jobSeekerId(jobSeekerId)
                        .qualificationId(qualificationId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<JobSeekerQualification> selectActiveByJobSeekerId(Long jobSeekerId) {
        if (jobSeekerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(JobSeekerQualificationSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<JobSeekerQualification> selectAllByFilters(JobSeekerQualificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobSeekerQualificationSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobSeekerQualificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobSeekerQualificationSearchFilter());
    }
}
