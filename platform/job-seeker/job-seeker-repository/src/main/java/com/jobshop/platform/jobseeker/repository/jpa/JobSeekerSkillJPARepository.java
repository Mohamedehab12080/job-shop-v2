package com.jobshop.platform.jobseeker.repository.jpa;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobSeekerSkillJPARepository extends JpaRepository<JobSeekerSkill, Long> {
    Optional<JobSeekerSkill> findByIdAndSoftDeletionIsDeletedFalse(Long id);

    Optional<JobSeekerSkill> findByJobSeekerIdAndSkillId(Long jobSeekerId, Long skillId);

    List<JobSeekerSkill> findByJobSeekerIdAndSoftDeletionIsDeletedFalse(Long jobSeekerId);
}
