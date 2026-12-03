package com.jobshop.platform.application.repository.jpa;

import com.jobshop.platform.application.model.entity.ApplicationQualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ApplicationQualificationJPARepository extends JpaRepository<ApplicationQualification, Long> {
    List<ApplicationQualification> findByApplicationIdOrderByIdAsc(Long applicationId);

    List<ApplicationQualification> findByApplicationIdInOrderByIdAsc(Collection<Long> applicationIds);
}
