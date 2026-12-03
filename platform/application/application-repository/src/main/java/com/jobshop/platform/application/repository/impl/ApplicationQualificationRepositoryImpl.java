package com.jobshop.platform.application.repository.impl;

import com.jobshop.platform.application.api.repository.ApplicationQualificationRepository;
import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.repository.jpa.ApplicationQualificationJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ApplicationQualificationRepositoryImpl implements ApplicationQualificationRepository {
    private final ApplicationQualificationJPARepository jpaRepository;

    @Override
    public List<ApplicationQualification> insertAll(List<ApplicationQualification> qualifications) {
        if (qualifications == null || qualifications.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(qualifications);
    }

    @Override
    public List<ApplicationQualification> selectByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationIdOrderByIdAsc(applicationId);
    }

    @Override
    public List<ApplicationQualification> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByApplicationIdInOrderByIdAsc(applicationIds);
    }
}
