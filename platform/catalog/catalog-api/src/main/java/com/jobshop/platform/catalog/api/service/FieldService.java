package com.jobshop.platform.catalog.api.service;

import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.generated.FieldDTO;
import com.jobshop.platform.catalog.model.generated.FieldVTO;

import java.util.List;

public interface FieldService {
    FieldVTO createField(FieldDTO request);

    List<FieldVTO> getFields(String query, Boolean availableForCompany, int page, int size);

    FieldVTO getFieldById(Long id);

    Field getFieldValidated(Long id);
}
