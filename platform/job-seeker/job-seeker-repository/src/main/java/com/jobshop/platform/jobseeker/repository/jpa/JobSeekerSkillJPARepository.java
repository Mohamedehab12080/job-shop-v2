package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobSeekerSkillJPARepository extends JpaRepository<JobSeekerSkill, Long> {
}
