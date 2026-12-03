package com.jobshop.platform.jobseeker.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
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
@LogClass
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
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerSkillSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public Optional<JobSeekerSkill> selectByJobSeekerIdAndSkillId(Long jobSeekerId, Long skillId) {
        if (jobSeekerId == null || skillId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(JobSeekerSkillSearchFilter.builder()
                        .jobSeekerId(jobSeekerId)
                        .skillId(skillId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<JobSeekerSkill> selectActiveByJobSeekerId(Long jobSeekerId) {
        if (jobSeekerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(JobSeekerSkillSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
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
