package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.platform.jobseeker.api.repository.JobSeekerSkillRepository;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSkillSearchFilter;
import com.jobshop.platform.jobseeker.repository.jpa.JobSeekerSkillJPARepository;
import com.jobshop.platform.jobseeker.repository.query.JobSeekerSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JobSeekerSkillRepositoryImpl implements JobSeekerSkillRepository {
    private final JobSeekerSkillJPARepository jpaRepository;
    private final JobSeekerSkillQueryBuilder queryBuilder;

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

    @Override
    public List<JobSeekerSkill> selectAllByFilters(JobSeekerSkillSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobSeekerSkillSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobSeekerSkillSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobSeekerSkillSearchFilter());
    }
}
