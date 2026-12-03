package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.EmployerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployerProfileJPARepository extends JpaRepository<EmployerProfile, Long> {
    Optional<EmployerProfile> findByEmployerId(Long employerId);
}
