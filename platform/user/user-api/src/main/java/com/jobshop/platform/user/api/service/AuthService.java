package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.dto.AuthResponseVTO;
import com.jobshop.platform.user.model.dto.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.dto.SigninRequest;
import com.jobshop.platform.user.model.dto.SignupCompanyRequest;
import com.jobshop.platform.user.model.dto.SignupJobSeekerRequest;

public interface AuthService {
    AuthResponseVTO signupJobSeeker(SignupJobSeekerRequest request);

    AuthResponseVTO signupCompany(SignupCompanyRequest request);

    AuthResponseVTO signin(SigninRequest request);

    void verifyEmail(String token);

    void requestPasswordReset(String email);

    void confirmPasswordReset(PasswordResetConfirmRequest request);
}
