package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobSeekerJPARepository extends JpaRepository<JobSeeker, Long> {
}
