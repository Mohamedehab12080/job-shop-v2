package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.CompanyProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyProfileJPARepository extends JpaRepository<CompanyProfile, Long> {
}
