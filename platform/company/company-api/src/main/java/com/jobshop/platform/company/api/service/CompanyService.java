package com.jobshop.platform.company.api.service;

import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.generated.CompanyProfileVTO;
import com.jobshop.platform.company.model.generated.UpdateCompanyProfileRequest;

public interface CompanyService {
    CompanyProfileVTO getMyCompany();

    CompanyProfileVTO updateMyCompany(UpdateCompanyProfileRequest request);

    CompanyProfileVTO getCompanyProfile(Long companyId);

    CompanyAdmin getCompanyAdminValidated(Long companyAdminId);

    CompanyAdmin getOrCreateCompanyAdminForCurrentUser();

    CompanyProfile getOrCreateProfileByCompanyAdminId(Long companyAdminId);
}
