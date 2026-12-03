package com.jobshop.platform.jobseeker.repository.impl;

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
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public Optional<JobSeekerQualification> selectByJobSeekerIdAndQualificationId(Long jobSeekerId, Long qualificationId) {
        return jpaRepository.findByJobSeekerIdAndQualificationId(jobSeekerId, qualificationId);
    }

    @Override
    public List<JobSeekerQualification> selectActiveByJobSeekerId(Long jobSeekerId) {
        return jpaRepository.findByJobSeekerIdAndSoftDeletionIsDeletedFalse(jobSeekerId);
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
