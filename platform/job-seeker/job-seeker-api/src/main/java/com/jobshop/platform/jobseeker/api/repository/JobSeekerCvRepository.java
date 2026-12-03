package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerCvSearchFilter;

import java.util.List;
import java.util.Optional;

public interface JobSeekerCvRepository {
    JobSeekerCv insert(JobSeekerCv cv);

    JobSeekerCv update(JobSeekerCv cv);

    Optional<JobSeekerCv> selectById(Long id);

    List<JobSeekerCv> selectActiveByJobSeekerId(Long jobSeekerId);

    List<JobSeekerCv> selectAllByFilters(JobSeekerCvSearchFilter filter);

    Long countAllByFilters(JobSeekerCvSearchFilter filter);
}
