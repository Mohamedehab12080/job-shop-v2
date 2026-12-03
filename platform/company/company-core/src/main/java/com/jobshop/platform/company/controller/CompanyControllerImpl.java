package com.jobshop.platform.company.controller;

import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.controller.config.SecurityAPIScopes;
import com.jobshop.platform.company.controller.generated.CompanyController;
import com.jobshop.platform.company.model.generated.CompanyProfileVTO;
import com.jobshop.platform.company.model.generated.UpdateCompanyProfileRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CompanyControllerImpl implements CompanyController {

    private final CompanyService companyService;

    @Override
    public ResponseEntity<CompanyProfileVTO> _getCompanyProfile(Long companyId) {
        return ResponseEntity.ok(companyService.getCompanyProfile(companyId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_COMPANY})
    public ResponseEntity<CompanyProfileVTO> _getMyCompany() {
        return ResponseEntity.ok(companyService.getMyCompany());
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_COMPANY})
    public ResponseEntity<CompanyProfileVTO> _updateMyCompany(UpdateCompanyProfileRequest request) {
        return ResponseEntity.ok(companyService.updateMyCompany(request));
    }
}
