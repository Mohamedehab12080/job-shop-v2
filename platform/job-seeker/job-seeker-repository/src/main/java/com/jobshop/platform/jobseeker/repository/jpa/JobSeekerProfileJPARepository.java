package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobSeekerProfileJPARepository extends JpaRepository<JobSeekerProfile, Long> {
    Optional<JobSeekerProfile> findByJobSeekerId(Long jobSeekerId);
}
