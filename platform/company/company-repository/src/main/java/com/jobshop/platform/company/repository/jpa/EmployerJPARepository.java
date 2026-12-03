package com.jobshop.platform.company.repository.jpa;

import com.jobshop.platform.company.model.entity.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployerJPARepository extends JpaRepository<Employer, Long> {
    Optional<Employer> findByUserId(Long userId);

    List<Employer> findByCompanyAdminIdAndSoftDeletionIsDeletedFalse(Long companyAdminId);
}
