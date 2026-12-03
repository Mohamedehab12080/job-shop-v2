package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface CompanyFieldSkillJPARepository extends JpaRepository<CompanyFieldSkill, Long> {
    List<CompanyFieldSkill> findByCompanyFieldIdIn(Collection<Long> companyFieldIds);

    void deleteByCompanyFieldId(Long companyFieldId);
}
