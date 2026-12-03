package com.jobshop.lib.common.model.interfaces;


import java.io.Serializable;

/** Implemented by enums, so serializable; declared here for {@link com.jobshop.lib.common.model.exception.AppException}. */
public interface Errors extends Serializable {
    Domains domain();

    String code();

    String messageEn();

    String messageAr();

    String name();

    default String label() {
        return this.name();
    }


    default String getFullMessage() {
        return "[" + getFullCode() + "] [" + label() + "]: " + messageEn();
    }

    default String getFullCode() {
        return domain() + "-" + code();
    }

    /** HTTP status code returned by RESTGlobalExceptionHandler for BusinessException (defaults to 400). */
    default int httpStatusCode() {
        return 400;
    }
}
