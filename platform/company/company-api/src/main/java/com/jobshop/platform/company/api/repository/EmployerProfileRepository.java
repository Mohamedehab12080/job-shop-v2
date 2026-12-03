package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.EmployerProfile;

import java.util.Optional;

public interface EmployerProfileRepository {
    EmployerProfile insert(EmployerProfile entity);

    EmployerProfile update(EmployerProfile entity);

    Optional<EmployerProfile> selectByEmployerId(Long employerId);
}
