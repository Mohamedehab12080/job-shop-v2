package com.jobshop.lib.common.model.exception;

import lombok.Getter;
import com.jobshop.lib.common.model.interfaces.Errors;

@Getter
public class BusinessException extends AppException {
    private static final long serialVersionUID = 1L;

    public BusinessException(Errors error) {
        super(error);
    }

    public BusinessException(Errors error, Object... args) {
        super(error, args);
    }

    public BusinessException(Throwable cause, Errors error, Object... args) {
        super(error, cause, args);
    }

    public BusinessException(InternalServerException intEx, Errors error) {
        super(intEx, error);
    }

    public BusinessException(InternalServerException intEx, Errors error, Object... args) {
        super(intEx, error, args);
    }

    public BusinessException(InternalServerException intEx, Throwable cause, Errors error, Object... args) {
        super(intEx, error, cause, args);
    }

}
