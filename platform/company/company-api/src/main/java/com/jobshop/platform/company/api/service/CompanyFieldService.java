package com.jobshop.platform.company.api.service;

import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.generated.CompanyFieldJobVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldVTO;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.UpdateCompanyFieldRequest;

import java.util.List;

public interface CompanyFieldService {
    CompanyFieldVTO createCompanyField(CreateCompanyFieldRequest request);

    List<CompanyFieldVTO> getCompanyFields(Long companyId);

    CompanyFieldVTO updateCompanyField(Long fieldId, UpdateCompanyFieldRequest request);

    CompanyStatusVTO deleteCompanyField(Long fieldId);

    List<CompanyFieldJobVTO> getCompanyFieldJobs(Long fieldId);

    CompanyField getCompanyFieldValidated(Long companyFieldId);

    List<CompanyFieldVTO> toCompanyFieldVTOs(List<CompanyField> fields);
}
