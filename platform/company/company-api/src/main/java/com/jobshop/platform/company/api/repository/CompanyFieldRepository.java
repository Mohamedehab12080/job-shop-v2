package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.filter.CompanyFieldSearchFilter;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CompanyFieldRepository {
    CompanyField insert(CompanyField entity);

    CompanyField update(CompanyField entity);

    void deleteWithChildren(CompanyField entity);

    Optional<CompanyField> selectById(Long id);

    Optional<CompanyField> selectByCompanyAdminIdAndFieldId(Long companyAdminId, Long fieldId);

    List<CompanyField> selectByCompanyAdminId(Long companyAdminId);

    List<CompanyField> selectByIds(Collection<Long> ids);

    void replaceSkills(Long companyFieldId, List<CompanyFieldSkill> skills);

    void replaceQualifications(Long companyFieldId, List<CompanyFieldQualification> qualifications);

    void replaceJobs(Long companyFieldId, List<CompanyFieldJob> jobs);

    List<CompanyFieldSkill> findSkillsByCompanyFieldIds(Collection<Long> companyFieldIds);

    List<CompanyFieldQualification> findQualificationsByCompanyFieldIds(Collection<Long> companyFieldIds);

    List<CompanyFieldJob> findJobsByCompanyFieldIds(Collection<Long> companyFieldIds);

    List<CompanyField> selectAllByFilters(CompanyFieldSearchFilter filter);

    Long countAllByFilters(CompanyFieldSearchFilter filter);
}
