package com.jobshop.lib.session.core.service;

import com.jobshop.lib.session.api.service.StackRequestContext;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Stack values of the request context, kept in {@link RequestContextStore}; the top of the stack is also the key's value
 * ({@code RequestContext.get(key)}) and, for a logged key, its MDC value.
 */
@Service
@RequiredArgsConstructor
public class StackThreadLocalRequestContext implements StackRequestContext {

    @Override
    public void pushInStack(RequestContextKeys key, String value) {
        RequestContextStore.push(key, value);
    }

    @Override
    public String popFromStack(RequestContextKeys key) {
        return RequestContextStore.pop(key);
    }

    @Override
    public String getTopFromStack(RequestContextKeys key) {
        return RequestContextStore.get(key, String.class);
    }

    @Override
    public Boolean containsKey(RequestContextKeys key) {
        return RequestContextStore.containsKey(key);
    }
}
