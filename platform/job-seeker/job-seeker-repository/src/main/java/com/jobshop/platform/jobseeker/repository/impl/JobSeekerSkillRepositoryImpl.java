package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.platform.jobseeker.api.repository.JobSeekerSkillRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerSkillJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JobSeekerSkillRepositoryImpl implements JobSeekerSkillRepository {
    private final JobSeekerSkillJPARepository jpaRepository;

    @Override
    public JobSeekerSkill insert(JobSeekerSkill skill) {
        return jpaRepository.save(skill);
    }

    @Override
    public JobSeekerSkill update(JobSeekerSkill skill) {
        return jpaRepository.save(skill);
    }

    @Override
    public Optional<JobSeekerSkill> selectById(Long id) {
        return jpaRepository.findByIdAndSoftDeletionIsDeletedFalse(id);
    }

    @Override
    public Optional<JobSeekerSkill> selectByJobSeekerIdAndSkillId(Long jobSeekerId, Long skillId) {
        return jpaRepository.findByJobSeekerIdAndSkillId(jobSeekerId, skillId);
    }

    @Override
    public List<JobSeekerSkill> selectActiveByJobSeekerId(Long jobSeekerId) {
        return jpaRepository.findByJobSeekerIdAndSoftDeletionIsDeletedFalse(jobSeekerId);
    }
}
