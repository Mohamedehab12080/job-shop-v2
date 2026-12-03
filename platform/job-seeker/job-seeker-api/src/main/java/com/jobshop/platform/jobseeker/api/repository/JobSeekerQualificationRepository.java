package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerQualificationSearchFilter;

import java.util.List;
import java.util.Optional;

public interface JobSeekerQualificationRepository {
    JobSeekerQualification insert(JobSeekerQualification qualification);

    JobSeekerQualification update(JobSeekerQualification qualification);

    Optional<JobSeekerQualification> selectById(Long id);

    Optional<JobSeekerQualification> selectByJobSeekerIdAndQualificationId(Long jobSeekerId, Long qualificationId);

    List<JobSeekerQualification> selectActiveByJobSeekerId(Long jobSeekerId);

    List<JobSeekerQualification> selectAllByFilters(JobSeekerQualificationSearchFilter filter);

    Long countAllByFilters(JobSeekerQualificationSearchFilter filter);
}
