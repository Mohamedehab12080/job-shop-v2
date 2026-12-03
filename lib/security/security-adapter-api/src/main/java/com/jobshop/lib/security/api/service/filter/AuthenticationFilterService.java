package com.jobshop.lib.security.api.service.filter;

public interface AuthenticationFilterService {
    void filterJWTRequest(Object... args);

    void filterInternalRequest(Object... args);

    void filterServiceAuthentication(Object... args);
}
