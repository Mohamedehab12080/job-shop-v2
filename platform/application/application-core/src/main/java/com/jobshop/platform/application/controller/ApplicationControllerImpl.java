package com.jobshop.platform.application.controller;

import com.jobshop.platform.application.api.service.ApplicationService;
import com.jobshop.platform.application.controller.config.SecurityAPIScopes;
import com.jobshop.platform.application.controller.generated.ApplicationController;
import com.jobshop.platform.application.model.generated.ApplicationEligibilityVTO;
import com.jobshop.platform.application.model.generated.ApplicationPageVTO;
import com.jobshop.platform.application.model.generated.ApplicationStatusVTO;
import com.jobshop.platform.application.model.generated.ApplicationVTO;
import com.jobshop.platform.application.model.generated.ApplyRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ApplicationControllerImpl implements ApplicationController {

    private final ApplicationService applicationService;

    @Override
    @Secured({SecurityAPIScopes.SC_REVIEW_POST_APPLICATIONS})
    public ResponseEntity<ApplicationVTO> _acceptApplication(Long applicationId) {
        return ResponseEntity.ok(applicationService.acceptApplication(applicationId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_APPLICATIONS})
    public ResponseEntity<ApplicationEligibilityVTO> _checkApplicationEligibility(Long postId) {
        return ResponseEntity.ok(applicationService.checkApplicationEligibility(postId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_APPLICATIONS})
    public ResponseEntity<ApplicationPageVTO> _getMyApplications(Integer page, Integer size) {
        return ResponseEntity.ok(applicationService.getMyApplications(page, size));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_REVIEW_POST_APPLICATIONS})
    public ResponseEntity<List<ApplicationVTO>> _getRankedPostApplications(Long postId) {
        return ResponseEntity.ok(applicationService.getRankedPostApplications(postId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_REVIEW_POST_APPLICATIONS})
    public ResponseEntity<ApplicationVTO> _rejectApplication(Long applicationId) {
        return ResponseEntity.ok(applicationService.rejectApplication(applicationId));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_APPLICATIONS})
    public ResponseEntity<ApplicationVTO> _submitApplication(Long postId, ApplyRequest applyRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(applicationService.submitApplication(postId, applyRequest));
    }

    @Override
    @Secured({SecurityAPIScopes.SC_MANAGE_OWN_APPLICATIONS})
    public ResponseEntity<ApplicationStatusVTO> _withdrawApplication(Long applicationId) {
        return ResponseEntity.ok(applicationService.withdrawApplication(applicationId));
    }
}
