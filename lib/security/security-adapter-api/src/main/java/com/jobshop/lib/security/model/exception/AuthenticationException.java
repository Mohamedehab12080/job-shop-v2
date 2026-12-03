package com.jobshop.lib.security.model.exception;

import lombok.Getter;
import com.jobshop.lib.common.model.exception.AppException;
import com.jobshop.lib.common.model.interfaces.Errors;


@Getter
public class AuthenticationException extends AppException {
    private static final long serialVersionUID = 1L;

    public AuthenticationException(Errors error) {
        super(error);
    }

    public AuthenticationException(Errors error, Object... args) {
        super(error, args);
    }
}
