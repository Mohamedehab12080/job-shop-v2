package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyAdminJPARepository extends JpaRepository<CompanyAdmin, Long> {
    Optional<CompanyAdmin> findByUserId(Long userId);

    boolean existsByCompanyNameIgnoreCase(String companyName);

    boolean existsByCompanyNameIgnoreCaseAndIdNot(String companyName, Long id);
}
