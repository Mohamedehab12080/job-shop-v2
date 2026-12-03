package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobSeekerQualificationJPARepository extends JpaRepository<JobSeekerQualification, Long> {
}
