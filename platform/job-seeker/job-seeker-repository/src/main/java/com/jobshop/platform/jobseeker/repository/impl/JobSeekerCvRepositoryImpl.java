package com.jobshop.platform.jobseeker.repository.impl;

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
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public List<JobSeekerCv> selectActiveByJobSeekerId(Long jobSeekerId) {
        return jpaRepository.findByJobSeekerIdAndSoftDeletionIsDeletedFalse(jobSeekerId);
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
