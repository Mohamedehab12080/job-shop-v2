package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface CompanyFieldQualificationJPARepository extends JpaRepository<CompanyFieldQualification, Long> {
    List<CompanyFieldQualification> findByCompanyFieldIdIn(Collection<Long> companyFieldIds);

    void deleteByCompanyFieldId(Long companyFieldId);
}
