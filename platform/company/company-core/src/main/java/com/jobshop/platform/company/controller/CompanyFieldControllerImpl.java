package com.jobshop.platform.company.controller;

import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.controller.config.SecurityAPIScopes;
import com.jobshop.platform.company.controller.generated.CompanyFieldController;
import com.jobshop.platform.company.model.generated.CompanyFieldJobVTO;
import com.jobshop.platform.company.model.generated.CompanyFieldVTO;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.CreateCompanyFieldRequest;
import com.jobshop.platform.company.model.generated.UpdateCompanyFieldRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CompanyFieldControllerImpl implements CompanyFieldController {

    private final CompanyFieldService companyFieldService;

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_COMPANY})
    public ResponseEntity<CompanyFieldVTO> _createCompanyField(CreateCompanyFieldRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyFieldService.createCompanyField(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_COMPANY})
    public ResponseEntity<CompanyStatusVTO> _deleteCompanyField(Long fieldId) {
        return ResponseEntity.ok(companyFieldService.deleteCompanyField(fieldId));
    }

    @Override
    public ResponseEntity<List<CompanyFieldJobVTO>> _getCompanyFieldJobs(Long fieldId) {
        return ResponseEntity.ok(companyFieldService.getCompanyFieldJobs(fieldId));
    }

    @Override
    public ResponseEntity<List<CompanyFieldVTO>> _getCompanyFields(Long companyId) {
        return ResponseEntity.ok(companyFieldService.getCompanyFields(companyId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_COMPANY})
    public ResponseEntity<CompanyFieldVTO> _updateCompanyField(Long fieldId, UpdateCompanyFieldRequest request) {
        return ResponseEntity.ok(companyFieldService.updateCompanyField(fieldId, request));
    }
}
