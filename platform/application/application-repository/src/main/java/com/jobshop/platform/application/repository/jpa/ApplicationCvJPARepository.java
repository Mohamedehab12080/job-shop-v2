package com.jobshop.platform.application.repository.jpa;

import com.jobshop.platform.application.model.entity.ApplicationCv;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ApplicationCvJPARepository extends JpaRepository<ApplicationCv, Long> {
    Optional<ApplicationCv> findByApplicationId(Long applicationId);

    List<ApplicationCv> findByApplicationIdIn(Collection<Long> applicationIds);
}
