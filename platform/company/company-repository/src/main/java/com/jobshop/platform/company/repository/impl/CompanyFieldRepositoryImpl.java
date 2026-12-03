package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.filter.CompanyFieldSearchFilter;
import com.jobshop.platform.company.repository.jpa.CompanyFieldJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldJobJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldQualificationJPARepository;
import com.jobshop.platform.company.repository.jpa.CompanyFieldSkillJPARepository;
import com.jobshop.platform.company.repository.query.CompanyFieldQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CompanyFieldRepositoryImpl implements CompanyFieldRepository {

    private final CompanyFieldJPARepository jpaRepository;
    private final CompanyFieldSkillJPARepository skillJpaRepository;
    private final CompanyFieldQualificationJPARepository qualificationJpaRepository;
    private final CompanyFieldJobJPARepository jobJpaRepository;
    private final CompanyFieldQueryBuilder queryBuilder;

    @Override
    public CompanyField insert(CompanyField entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public CompanyField update(CompanyField entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public void deleteWithChildren(CompanyField entity) {
        Long companyFieldId = entity.getId();
        skillJpaRepository.deleteByCompanyFieldId(companyFieldId);
        qualificationJpaRepository.deleteByCompanyFieldId(companyFieldId);
        jobJpaRepository.deleteByCompanyFieldId(companyFieldId);
        skillJpaRepository.flush();
        jpaRepository.delete(entity);
        jpaRepository.flush();
    }

    @Override
    public Optional<CompanyField> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<CompanyField> selectByCompanyAdminIdAndFieldId(Long companyAdminId, Long fieldId) {
        return jpaRepository.findByCompanyAdminIdAndFieldId(companyAdminId, fieldId);
    }

    @Override
    public List<CompanyField> selectByCompanyAdminId(Long companyAdminId) {
        return jpaRepository.findByCompanyAdminIdAndSoftDeletionIsDeletedFalse(companyAdminId);
    }

    @Override
    public List<CompanyField> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findAllById(ids);
    }

    @Override
    public void replaceSkills(Long companyFieldId, List<CompanyFieldSkill> skills) {
        skillJpaRepository.deleteByCompanyFieldId(companyFieldId);
        skillJpaRepository.flush();
        if (skills != null && !skills.isEmpty()) {
            skillJpaRepository.saveAll(skills);
        }
    }

    @Override
    public void replaceQualifications(Long companyFieldId, List<CompanyFieldQualification> qualifications) {
        qualificationJpaRepository.deleteByCompanyFieldId(companyFieldId);
        qualificationJpaRepository.flush();
        if (qualifications != null && !qualifications.isEmpty()) {
            qualificationJpaRepository.saveAll(qualifications);
        }
    }

    @Override
    public void replaceJobs(Long companyFieldId, List<CompanyFieldJob> jobs) {
        jobJpaRepository.deleteByCompanyFieldId(companyFieldId);
        jobJpaRepository.flush();
        if (jobs != null && !jobs.isEmpty()) {
            jobJpaRepository.saveAll(jobs);
        }
    }

    @Override
    public List<CompanyFieldSkill> findSkillsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return Collections.emptyList();
        }
        return skillJpaRepository.findByCompanyFieldIdIn(companyFieldIds);
    }

    @Override
    public List<CompanyFieldQualification> findQualificationsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return Collections.emptyList();
        }
        return qualificationJpaRepository.findByCompanyFieldIdIn(companyFieldIds);
    }

    @Override
    public List<CompanyFieldJob> findJobsByCompanyFieldIds(Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jobJpaRepository.findByCompanyFieldIdIn(companyFieldIds);
    }

    @Override
    public List<CompanyField> selectAllByFilters(CompanyFieldSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new CompanyFieldSearchFilter());
    }

    @Override
    public Long countAllByFilters(CompanyFieldSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new CompanyFieldSearchFilter());
    }
}
