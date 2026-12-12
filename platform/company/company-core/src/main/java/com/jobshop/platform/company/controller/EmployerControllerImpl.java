package com.jobshop.platform.company.controller;

import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.company.controller.config.SecurityAPIScopes;
import com.jobshop.platform.company.controller.generated.EmployerController;
import com.jobshop.platform.company.model.generated.AssignEmployerFieldsRequest;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.EmployerFieldVTO;
import com.jobshop.platform.company.model.generated.EmployerVTO;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.company.model.generated.UpdateEmployerProfileRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EmployerControllerImpl implements EmployerController {

    private final EmployerService employerService;

    @Override
    @Secured({SecurityAPIScopes.SC_PROVISION_EMPLOYER})
    public ResponseEntity<List<EmployerFieldVTO>> _assignEmployerFields(
            Long employerId, AssignEmployerFieldsRequest request) {
        return ResponseEntity.ok(employerService.assignEmployerFields(employerId, request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_PROVISION_EMPLOYER})
    public ResponseEntity<CompanyStatusVTO> _deleteEmployer(Long employerId) {
        return ResponseEntity.ok(employerService.deleteEmployer(employerId));
    }

    @Override
    public ResponseEntity<List<EmployerVTO>> _getCompanyEmployers(Long companyId) {
        return ResponseEntity.ok(employerService.getCompanyEmployers(companyId));
    }

    @Override
    public ResponseEntity<EmployerVTO> _getEmployerById(Long employerId) {
        return ResponseEntity.ok(employerService.getEmployerById(employerId));
    }

    @Override
    public ResponseEntity<List<EmployerFieldVTO>> _getEmployerFields(Long employerId) {
        return ResponseEntity.ok(employerService.getEmployerFields(employerId));
    }

    @Override
    public ResponseEntity<EmployerVTO> _getEmployerProfile(Long employerId) {
        return ResponseEntity.ok(employerService.getEmployerProfile(employerId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_EMPLOYER_SELF})
    public ResponseEntity<EmployerVTO> _getMyEmployerProfile() {
        return ResponseEntity.ok(employerService.getMyEmployerProfile());
    }

    @Override
    @Secured({SecurityAPIScopes.SC_PROVISION_EMPLOYER})
    public ResponseEntity<EmployerVTO> _provisionEmployer(ProvisionEmployerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employerService.provisionEmployer(request));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_EMPLOYER_SELF})
    public ResponseEntity<EmployerVTO> _updateMyEmployerProfile(UpdateEmployerProfileRequest request) {
        return ResponseEntity.ok(employerService.updateMyEmployerProfile(request));
    }
}
