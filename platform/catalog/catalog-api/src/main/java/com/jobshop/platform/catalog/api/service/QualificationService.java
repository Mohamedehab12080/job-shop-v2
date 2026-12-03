package com.jobshop.platform.catalog.api.service;

import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.generated.QualificationDTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;

import java.util.Collection;
import java.util.List;

public interface QualificationService {
    QualificationVTO createQualification(QualificationDTO request);

    List<QualificationVTO> getQualifications(String query, int page, int size);

    QualificationVTO getQualificationById(Long id);

    Qualification getQualificationValidated(Long id);

    List<Qualification> getQualificationsValidated(Collection<Long> ids);
}
