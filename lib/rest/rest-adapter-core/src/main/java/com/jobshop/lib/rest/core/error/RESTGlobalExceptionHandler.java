package com.jobshop.lib.rest.core.error;

import feign.FeignException;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.jobshop.lib.common.model.exception.AppException;
import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.common.model.exception.InternalServerException;
import com.jobshop.lib.common.model.vto.ErrorVTO;
import com.jobshop.lib.rest.model.enums.RESTErrors;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
// right after security-adapter-core's RESTGlobalExceptionHandler: on an equal order the catch-all Exception handler
// below could answer the security errors (500 REST-0001 instead of 401 / 403)
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
public class RESTGlobalExceptionHandler {

    /** Reads error bodies of other services. */
    private static final ObjectMapper ERROR_BODY_MAPPER = new ObjectMapper().registerModule(new JavaTimeModule());

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorVTO> handleBusinessException(BusinessException _ex, WebRequest request) {
        ErrorVTO error = _ex.getArgs() != null ? ErrorVTO.of(_ex.getError(), _ex.getArgs()) : ErrorVTO.of(_ex.getError());

        StringBuilder errorLog = new StringBuilder();
        errorLog.append(_ex.getClass().getSimpleName()).append(": ").append(_ex.getMessage());

        Throwable _cause = _ex.getCause();

        while (_cause != null && _cause instanceof AppException appEx) {
            errorLog
                    .append("\nCaused by ")
                    .append(appEx.getClass().getSimpleName())
                    .append(": ")
                    .append(appEx.getMessage());

            _cause = _cause.getCause();
        }

        log.error(errorLog.toString());
        return ResponseEntity.status(_ex.getError().httpStatusCode()).body(error);
    }

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ErrorVTO> handleInternalServerException(InternalServerException _ex, WebRequest request) {
        log.error("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(ErrorVTO.of(RESTErrors.INTERNAL_SERVER_ERROR));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorVTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException _ex, WebRequest request) {
        ErrorVTO errorVTO = ErrorVTO.of(RESTErrors.INVALID_REQUEST);
        errorVTO.setReqBodyErrors(_ex.getBindingResult().getFieldErrors().stream()
                .map(err -> "Rejected Value: " + err.getRejectedValue() + ", Field: " + err.getField() + ", " + err.getDefaultMessage())
                .toList());
        log.error("{}: {}", _ex.getClass().getSimpleName(), RESTErrors.INVALID_REQUEST.getFullMessage(), _ex);
        return ResponseEntity.status(BAD_REQUEST).body(errorVTO);
    }

    // A constraint on a request parameter or path variable (e.g. @Size, @Min on a query parameter): 400, as a request body
    // field (ConstraintViolationException with a @Validated controller, HandlerMethodValidationException without)
    @ExceptionHandler({ConstraintViolationException.class, HandlerMethodValidationException.class})
    public ResponseEntity<ErrorVTO> handleParameterValidationException(Exception _ex, WebRequest request) {
        ErrorVTO errorVTO = ErrorVTO.of(RESTErrors.INVALID_REQUEST);
        if (_ex instanceof ConstraintViolationException ex)
            errorVTO.setReqBodyErrors(ex.getConstraintViolations().stream()
                    .map(v -> "Rejected Value: " + v.getInvalidValue() + ", Field: " + v.getPropertyPath() + ", " + v.getMessage())
                    .toList());
        else if (_ex instanceof HandlerMethodValidationException ex)
            errorVTO.setReqBodyErrors(ex.getAllErrors().stream()
                    .map(err -> String.valueOf(err.getDefaultMessage()))
                    .toList());
        log.error("{}: {}", _ex.getClass().getSimpleName(), RESTErrors.INVALID_REQUEST.getFullMessage(), _ex);
        return ResponseEntity.status(BAD_REQUEST).body(errorVTO);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErrorVTO> handleFeignException(FeignException _ex, WebRequest request) {
        String errorVTOStr = _ex.responseBody().map(byteArray -> new String(byteArray.array(), StandardCharsets.UTF_8)).orElse("{}");
        ErrorVTO errorVTO;
        try {
            errorVTO = ERROR_BODY_MAPPER.readValue(errorVTOStr, ErrorVTO.class);
        } catch (JsonProcessingException e) {
            // unchecked in Jackson 3; before, an unreadable body escaped the handler as JsonProcessingException
            log.error("Unreadable error body from a remote service: {}", errorVTOStr, e);
            errorVTO = ErrorVTO.of(RESTErrors.INTERNAL_SERVER_ERROR);
        }
        log.error("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return ResponseEntity.status(_ex.status()).body(errorVTO);
    }

    /** An unknown path: no controller and no static resource. */
    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
    public ResponseEntity<ErrorVTO> handleNotFound(Exception _ex, WebRequest request) {
        log.warn("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return ResponseEntity.status(NOT_FOUND).body(ErrorVTO.of(RESTErrors.NOT_FOUND));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorVTO> handleMethodNotSupported(HttpRequestMethodNotSupportedException _ex,
                                                             WebRequest request) {
        log.warn("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        ResponseEntity.BodyBuilder response = ResponseEntity.status(METHOD_NOT_ALLOWED);
        if (_ex.getSupportedHttpMethods() != null)
            response.allow(_ex.getSupportedHttpMethods().toArray(HttpMethod[]::new));
        return response.body(ErrorVTO.of(RESTErrors.METHOD_NOT_ALLOWED));
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorVTO> handleMediaTypeNotSupported(HttpMediaTypeNotSupportedException _ex,
                                                                WebRequest request) {
        log.warn("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        return ResponseEntity.status(UNSUPPORTED_MEDIA_TYPE).body(ErrorVTO.of(RESTErrors.UNSUPPORTED_MEDIA_TYPE));
    }

    /** A body that is not valid JSON, or a value Jackson can't read (e.g. an unknown discriminator value). */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorVTO> handleMessageNotReadable(HttpMessageNotReadableException _ex, WebRequest request) {
        log.warn("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        ErrorVTO errorVTO = ErrorVTO.of(RESTErrors.INVALID_REQUEST);
        errorVTO.setReqBodyErrors(List.of("The request body can't be read"));
        return ResponseEntity.status(BAD_REQUEST).body(errorVTO);
    }

    /** A multipart upload that exceeds the container / Spring multipart limit. */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ErrorVTO> handleMaxUploadSizeExceeded(MaxUploadSizeExceededException _ex, WebRequest request) {
        log.warn("{}: {}", _ex.getClass().getSimpleName(), _ex.getMessage());
        ErrorVTO errorVTO = ErrorVTO.of(RESTErrors.INVALID_REQUEST);
        errorVTO.setReqBodyErrors(List.of("Uploaded file exceeds the maximum permitted size"));
        return ResponseEntity.status(PAYLOAD_TOO_LARGE).body(errorVTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorVTO> handleException(Exception _ex, WebRequest request) {
        // Check if the exception or any of its causes is a BusinessException
        Throwable cause = _ex;
        BusinessException businessEx = null;

        while (cause != null) {
            if (cause instanceof BusinessException) {
                businessEx = (BusinessException) cause;
                break;
            }
            cause = cause.getCause();
        }

        if (businessEx != null) {
            ErrorVTO error = businessEx.getArgs() != null ?
                    ErrorVTO.of(businessEx.getError(), businessEx.getArgs()) :
                    ErrorVTO.of(businessEx.getError());
            log.error("{}: {}", _ex.getClass().getSimpleName(), RESTErrors.INTERNAL_SERVER_ERROR.getFullMessage(), _ex);
            return ResponseEntity.status(BAD_REQUEST).body(error);
        }
        log.error("{}: {}", _ex.getClass().getSimpleName(), RESTErrors.INTERNAL_SERVER_ERROR.getFullMessage(), _ex);
        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(ErrorVTO.of(RESTErrors.INTERNAL_SERVER_ERROR));
    }
}