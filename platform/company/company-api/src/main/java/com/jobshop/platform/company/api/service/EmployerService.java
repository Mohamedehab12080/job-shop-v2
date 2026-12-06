package com.jobshop.platform.company.api.service;

import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.generated.AssignEmployerFieldsRequest;
import com.jobshop.platform.company.model.generated.EmployerFieldVTO;
import com.jobshop.platform.company.model.generated.EmployerVTO;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.company.model.generated.UpdateEmployerProfileRequest;

import java.util.List;

public interface EmployerService {
    EmployerVTO provisionEmployer(ProvisionEmployerRequest request);

    List<EmployerVTO> getCompanyEmployers(Long companyId);

    CompanyStatusVTO deleteEmployer(Long employerId);

    List<EmployerFieldVTO> assignEmployerFields(Long employerId, AssignEmployerFieldsRequest request);

    List<EmployerFieldVTO> getEmployerFields(Long employerId);

    EmployerVTO getEmployerById(Long employerId);

    EmployerVTO getEmployerProfile(Long employerId);

    EmployerVTO getMyEmployerProfile();

    EmployerVTO updateMyEmployerProfile(UpdateEmployerProfileRequest request);

    Employer getEmployerValidated(Long employerId);

    Employer getEmployerByUserIdValidated(Long userId);

    void assertEmployerAuthorizedForCompanyField(Long employerId, Long companyFieldId);
}
