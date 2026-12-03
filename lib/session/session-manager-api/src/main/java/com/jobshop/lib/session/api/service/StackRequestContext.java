package com.jobshop.lib.session.api.service;

import com.jobshop.lib.session.model.interfaces.RequestContextKeys;

public interface StackRequestContext {

    void pushInStack(RequestContextKeys key, String value);

    String popFromStack(RequestContextKeys key);

    String getTopFromStack(RequestContextKeys key);

    Boolean containsKey(RequestContextKeys key);
}
