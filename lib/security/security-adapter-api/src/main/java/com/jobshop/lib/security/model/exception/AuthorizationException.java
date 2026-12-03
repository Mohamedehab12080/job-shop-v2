package com.jobshop.lib.security.model.exception;

import lombok.Getter;
import com.jobshop.lib.common.model.exception.AppException;
import com.jobshop.lib.common.model.interfaces.Errors;


@Getter
public class AuthorizationException extends AppException {
    private static final long serialVersionUID = 1L;

    public AuthorizationException(Errors error) {
        super(error);
    }

    public AuthorizationException(Errors error, Object... args) {
        super(error, args);
    }
}
