package com.jobshop.platform.jobseeker.api.repository;

import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;

import java.util.List;
import java.util.Optional;

public interface JobSeekerSkillRepository {
    JobSeekerSkill insert(JobSeekerSkill skill);

    JobSeekerSkill update(JobSeekerSkill skill);

    Optional<JobSeekerSkill> selectById(Long id);

    Optional<JobSeekerSkill> selectByJobSeekerIdAndSkillId(Long jobSeekerId, Long skillId);

    List<JobSeekerSkill> selectActiveByJobSeekerId(Long jobSeekerId);
}
