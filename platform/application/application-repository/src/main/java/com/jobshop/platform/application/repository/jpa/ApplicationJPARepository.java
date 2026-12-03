package com.jobshop.platform.application.repository.jpa;

import com.jobshop.platform.application.model.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationJPARepository extends JpaRepository<Application, Long> {
}
