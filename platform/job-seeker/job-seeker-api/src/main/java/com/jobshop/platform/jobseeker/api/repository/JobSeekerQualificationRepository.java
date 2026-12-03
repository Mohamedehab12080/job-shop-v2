package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;

import java.util.List;
import java.util.Optional;

public interface JobSeekerQualificationRepository {
    JobSeekerQualification insert(JobSeekerQualification qualification);

    JobSeekerQualification update(JobSeekerQualification qualification);

    Optional<JobSeekerQualification> selectById(Long id);

    Optional<JobSeekerQualification> selectByJobSeekerIdAndQualificationId(Long jobSeekerId, Long qualificationId);

    List<JobSeekerQualification> selectActiveByJobSeekerId(Long jobSeekerId);
}
