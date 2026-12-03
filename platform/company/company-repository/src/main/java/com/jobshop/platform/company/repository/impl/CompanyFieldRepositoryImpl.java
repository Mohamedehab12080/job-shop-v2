package com.jobshop.platform.company.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.filter.CompanyFieldJobSearchFilter;
import com.jobshop.platform.company.model.filter.CompanyFieldQualificationSearchFilter;
import com.jobshop.platform.company.model.filter.CompanyFieldSearchFilter;
import com.jobshop.platform.company.model.filter.CompanyFieldSkillSearchFilter;
import com.jobshop.platform.company.repository.jpa.CompanyFieldJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldJobJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldQualificationJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldSkillJPARepository;
import com.jobshop.platform.company.repository.query.CompanyFieldJobQueryBuilder;
import com.jobshop.platform.company.repository.query.CompanyFieldQualificationQueryBuilder;
import com.jobshop.platform.company.repository.query.CompanyFieldQueryBuilder;
import com.jobshop.platform.company.repository.query.CompanyFieldSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class CompanyFieldRepositoryImpl implements CompanyFieldRepository {

    private final CompanyFieldJPARepository jpaRepository;
    private final CompanyFieldSkillJPARepository skillJpaRepository;
    private final CompanyFieldQualificationJPARepository qualificationJpaRepository;
    private final CompanyFieldJobJPARepository jobJpaRepository;
    private final CompanyFieldQueryBuilder queryBuilder;
    private final CompanyFieldSkillQueryBuilder skillQueryBuilder;
    private final CompanyFieldQualificationQueryBuilder qualificationQueryBuilder;
    private final CompanyFieldJobQueryBuilder jobQueryBuilder;

    @Override
    public CompanyField insert(CompanyField entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public CompanyField update(CompanyField entity) {
        return jpaRepository.save(entity);
    }

    @Override
    @Transactional
    public void deleteWithChildren(CompanyField entity) {
        Long companyFieldId = entity.getId();
        deleteSkillsByCompanyFieldId(companyFieldId);
        deleteQualificationsByCompanyFieldId(companyFieldId);
        deleteJobsByCompanyFieldId(companyFieldId);
        skillJpaRepository.flush();
        jpaRepository.delete(entity);
        jpaRepository.flush();
    }

    @Override
    public Optional<CompanyField> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<CompanyField> selectByCompanyAdminIdAndFieldId(Long companyAdminId, Long fieldId) {
        if (companyAdminId == null || fieldId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(CompanyFieldSearchFilter.builder()
                        .companyAdminId(companyAdminId)
                        .fieldId(fieldId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<CompanyField> selectByCompanyAdminId(Long companyAdminId) {
        if (companyAdminId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(CompanyFieldSearchFilter.builder()
                .companyAdminId(companyAdminId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<CompanyField> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(CompanyFieldSearchFilter.builder()
                .ids(ids)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    @Transactional
    public void replaceSkills(Long companyFieldId, List<CompanyFieldSkill> skills) {
        deleteSkillsByCompanyFieldId(companyFieldId);
        skillJpaRepository.flush();
        if (skills != null && !skills.isEmpty()) {
            skillJpaRepository.saveAll(skills);
        }
    }

    @Override
    @Transactional
    public void replaceQualifications(Long companyFieldId, List<CompanyFieldQualification> qualifications) {
        deleteQualificationsByCompanyFieldId(companyFieldId);
        qualificationJpaRepository.flush();
        if (qualifications != null && !qualifications.isEmpty()) {
            qualificationJpaRepository.saveAll(qualifications);
        }
    }

    @Override
    @Transactional
    public void replaceJobs(Long companyFieldId, List<CompanyFieldJob> jobs) {
        deleteJobsByCompanyFieldId(companyFieldId);
        jobJpaRepository.flush();
        if (jobs != null && !jobs.isEmpty()) {
            jobJpaRepository.saveAll(jobs);
        }
    }

    @Override
    public List<CompanyFieldSkill> findSkillsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return List.of();
        }
        return skillQueryBuilder.selectAllByFilters(CompanyFieldSkillSearchFilter.builder()
                .companyFieldIds(companyFieldIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<CompanyFieldQualification> findQualificationsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return List.of();
        }
        return qualificationQueryBuilder.selectAllByFilters(CompanyFieldQualificationSearchFilter.builder()
                .companyFieldIds(companyFieldIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<CompanyFieldJob> findJobsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return List.of();
        }
        return jobQueryBuilder.selectAllByFilters(CompanyFieldJobSearchFilter.builder()
                .companyFieldIds(companyFieldIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<CompanyField> selectAllByFilters(CompanyFieldSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new CompanyFieldSearchFilter());
    }

    @Override
    public Long countAllByFilters(CompanyFieldSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new CompanyFieldSearchFilter());
    }

    private void deleteSkillsByCompanyFieldId(Long companyFieldId) {
        if (companyFieldId == null) {
            return;
        }
        List<CompanyFieldSkill> existing = skillQueryBuilder.selectAllByFilters(CompanyFieldSkillSearchFilter.builder()
                .companyFieldId(companyFieldId)
                .pagination(PaginationInfo.noPagination())
                .build());
        if (!existing.isEmpty()) {
            skillJpaRepository.deleteAll(existing);
        }
    }

    private void deleteQualificationsByCompanyFieldId(Long companyFieldId) {
        if (companyFieldId == null) {
            return;
        }
        List<CompanyFieldQualification> existing = qualificationQueryBuilder.selectAllByFilters(
                CompanyFieldQualificationSearchFilter.builder()
                        .companyFieldId(companyFieldId)
                        .pagination(PaginationInfo.noPagination())
                        .build());
        if (!existing.isEmpty()) {
            qualificationJpaRepository.deleteAll(existing);
        }
    }

    private void deleteJobsByCompanyFieldId(Long companyFieldId) {
        if (companyFieldId == null) {
            return;
        }
        List<CompanyFieldJob> existing = jobQueryBuilder.selectAllByFilters(CompanyFieldJobSearchFilter.builder()
                .companyFieldId(companyFieldId)
                .pagination(PaginationInfo.noPagination())
                .build());
        if (!existing.isEmpty()) {
            jobJpaRepository.deleteAll(existing);
        }
    }
}
