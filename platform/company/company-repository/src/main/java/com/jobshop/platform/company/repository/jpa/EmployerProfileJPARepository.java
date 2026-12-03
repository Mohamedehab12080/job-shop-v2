package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.EmployerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerProfileJPARepository extends JpaRepository<EmployerProfile, Long> {
}
