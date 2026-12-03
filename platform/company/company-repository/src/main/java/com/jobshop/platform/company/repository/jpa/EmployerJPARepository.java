package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerJPARepository extends JpaRepository<Employer, Long> {
}
