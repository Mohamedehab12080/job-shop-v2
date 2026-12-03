package com.jobshop.lib.session.model.interfaces;

public interface RequestContextKeys {
    String title();

    Boolean isList();

    Class<?> dataType();

    String name();
    default String label() {
        return this.name();
    }

    /**
     * Whether the value is also copied to the logging MDC, where log patterns ({@code %X{USER_ID}}) and the JSON logs
     * read it. Each key states it: false for a value that must not reach the logs (a secret). List keys are never
     * copied.
     */
    Boolean isLogged();
}
