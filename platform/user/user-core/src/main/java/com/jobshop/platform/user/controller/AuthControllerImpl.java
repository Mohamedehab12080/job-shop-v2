package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.AuthService;
import com.jobshop.platform.user.model.dto.AuthResponseVTO;
import com.jobshop.platform.user.model.dto.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.dto.PasswordResetRequest;
import com.jobshop.platform.user.model.dto.SigninRequest;
import com.jobshop.platform.user.model.dto.SignupCompanyRequest;
import com.jobshop.platform.user.model.dto.SignupJobSeekerRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthControllerImpl {
    private final AuthService authService;

    @PostMapping("/job-seekers/signup")
    public ResponseEntity<AuthResponseVTO> signupJobSeeker(@Valid @RequestBody SignupJobSeekerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupJobSeeker(request));
    }

    @PostMapping("/companies/signup")
    public ResponseEntity<AuthResponseVTO> signupCompany(@Valid @RequestBody SignupCompanyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupCompany(request));
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponseVTO> signin(@Valid @RequestBody SigninRequest request) {
        return ResponseEntity.ok(authService.signin(request));
    }

    @PostMapping("/verify-email")
    public ResponseEntity<Map<String, Object>> verifyEmail(@RequestParam("token") @NotBlank String token) {
        authService.verifyEmail(token);
        return ResponseEntity.ok(Map.of("status", true, "message", "Email verified successfully"));
    }

    @PostMapping("/password-reset/requests")
    public ResponseEntity<Map<String, Object>> requestPasswordReset(@Valid @RequestBody PasswordResetRequest request) {
        authService.requestPasswordReset(request.getEmail());
        return ResponseEntity.accepted().body(Map.of("status", true, "message", "Password reset instructions queued"));
    }

    @PostMapping("/password-reset/confirm")
    public ResponseEntity<Map<String, Object>> confirmPasswordReset(@Valid @RequestBody PasswordResetConfirmRequest request) {
        authService.confirmPasswordReset(request);
        return ResponseEntity.ok(Map.of("status", true, "message", "Password updated successfully"));
    }
}
