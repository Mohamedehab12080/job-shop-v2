package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.generated.AuthResponseVTO;
import com.jobshop.platform.user.model.generated.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;

public interface AuthService {
    AuthResponseVTO signupJobSeeker(SignupJobSeekerRequest request);

    AuthResponseVTO signupCompany(SignupCompanyRequest request);

    AuthResponseVTO signin(SigninRequest request);

    void verifyEmail(String token);

    void requestPasswordReset(String email);

    void confirmPasswordReset(PasswordResetConfirmRequest request);
}
