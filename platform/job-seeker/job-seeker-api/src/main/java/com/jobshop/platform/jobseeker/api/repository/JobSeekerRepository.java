package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSearchFilter;

import java.util.List;
import java.util.Optional;

public interface JobSeekerRepository {
    JobSeeker insert(JobSeeker jobSeeker);

    JobSeeker update(JobSeeker jobSeeker);

    Optional<JobSeeker> selectById(Long id);

    Optional<JobSeeker> selectByUserId(Long userId);

    List<JobSeeker> selectAllByFilters(JobSeekerSearchFilter filter);

    Long countAllByFilters(JobSeekerSearchFilter filter);
}
