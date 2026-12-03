package com.jobshop.platform.file.repository.jpa;

import com.jobshop.platform.file.model.entity.FlDomainConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileDomainConfigJPARepository extends JpaRepository<FlDomainConfig, Integer> {
}
