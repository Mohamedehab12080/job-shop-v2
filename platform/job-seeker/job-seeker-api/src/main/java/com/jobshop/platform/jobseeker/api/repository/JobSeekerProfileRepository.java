package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerProfileSearchFilter;

import java.util.List;
import java.util.Optional;

public interface JobSeekerProfileRepository {
    JobSeekerProfile insert(JobSeekerProfile profile);

    JobSeekerProfile update(JobSeekerProfile profile);

    Optional<JobSeekerProfile> selectByJobSeekerId(Long jobSeekerId);

    List<JobSeekerProfile> selectAllByFilters(JobSeekerProfileSearchFilter filter);

    Long countAllByFilters(JobSeekerProfileSearchFilter filter);
}
