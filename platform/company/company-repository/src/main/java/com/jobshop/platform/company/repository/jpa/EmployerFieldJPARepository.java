package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.EmployerField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface EmployerFieldJPARepository extends JpaRepository<EmployerField, Long> {
    List<EmployerField> findByEmployerId(Long employerId);

    List<EmployerField> findByEmployerIdIn(Collection<Long> employerIds);

    void deleteByEmployerId(Long employerId);

    void deleteByCompanyFieldId(Long companyFieldId);

    boolean existsByEmployerIdAndCompanyFieldId(Long employerId, Long companyFieldId);
}
