package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobSeekerCvJPARepository extends JpaRepository<JobSeekerCv, Long> {
}
