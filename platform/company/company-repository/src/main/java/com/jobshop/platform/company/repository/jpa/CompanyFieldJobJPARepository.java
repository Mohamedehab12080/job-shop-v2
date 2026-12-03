package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface CompanyFieldJobJPARepository extends JpaRepository<CompanyFieldJob, Long> {
    List<CompanyFieldJob> findByCompanyFieldIdIn(Collection<Long> companyFieldIds);

    void deleteByCompanyFieldId(Long companyFieldId);
}
