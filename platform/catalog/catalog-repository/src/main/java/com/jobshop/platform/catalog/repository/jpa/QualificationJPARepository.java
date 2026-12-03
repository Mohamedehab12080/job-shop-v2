package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.Qualification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QualificationJPARepository extends JpaRepository<Qualification, Long> {
}
