package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.AuthService;
import com.jobshop.platform.user.controller.generated.AuthController;
import com.jobshop.platform.user.model.generated.AuthResponseVTO;
import com.jobshop.platform.user.model.generated.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.generated.PasswordResetRequest;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import com.jobshop.platform.user.model.generated.StatusResponseVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {
    private final AuthService authService;

    @Override
    public ResponseEntity<AuthResponseVTO> _signupJobSeeker(SignupJobSeekerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupJobSeeker(request));
    }

    @Override
    public ResponseEntity<AuthResponseVTO> _signupCompany(SignupCompanyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupCompany(request));
    }

    @Override
    public ResponseEntity<AuthResponseVTO> _signin(SigninRequest request) {
        return ResponseEntity.ok(authService.signin(request));
    }

    @Override
    public ResponseEntity<StatusResponseVTO> _verifyEmail(String token) {
        authService.verifyEmail(token);
        return ResponseEntity.ok(StatusResponseVTO.builder()
                .status(true)
                .message("Email verified successfully")
                .build());
    }

    @Override
    public ResponseEntity<StatusResponseVTO> _requestPasswordReset(PasswordResetRequest request) {
        authService.requestPasswordReset(request.getEmail());
        return ResponseEntity.accepted().body(StatusResponseVTO.builder()
                .status(true)
                .message("Password reset instructions queued")
                .build());
    }

    @Override
    public ResponseEntity<StatusResponseVTO> _confirmPasswordReset(PasswordResetConfirmRequest request) {
        authService.confirmPasswordReset(request);
        return ResponseEntity.ok(StatusResponseVTO.builder()
                .status(true)
                .message("Password updated successfully")
                .build());
    }
}
