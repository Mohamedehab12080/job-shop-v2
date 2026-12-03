package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyFieldJPARepository extends JpaRepository<CompanyField, Long> {
    Optional<CompanyField> findByCompanyAdminIdAndFieldId(Long companyAdminId, Long fieldId);

    List<CompanyField> findByCompanyAdminIdAndSoftDeletionIsDeletedFalse(Long companyAdminId);
}
