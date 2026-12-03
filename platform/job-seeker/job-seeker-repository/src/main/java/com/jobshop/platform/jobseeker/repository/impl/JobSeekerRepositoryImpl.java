package com.jobshop.platform.jobseeker.repository.impl;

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
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public Optional<JobSeeker> selectByUserId(Long userId) {
        return jpaRepository.findByUserIdAndSoftDeletionIsDeletedFalse(userId);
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
