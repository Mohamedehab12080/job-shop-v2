package com.jobshop.lib.common.model.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import com.jobshop.lib.common.model.interfaces.Errors;

@Getter
public class InternalServerException extends AppException {
    private static final long serialVersionUID = 1L;

    public InternalServerException(Errors error) {
        super(error);
    }

    public InternalServerException(Errors error, Object... args) {
        super(error, args);
    }
}
