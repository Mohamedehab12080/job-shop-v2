package com.jobshop.lib.session.api.service;


import com.jobshop.lib.session.model.interfaces.RequestContextKeys;

import java.util.List;
import java.util.Map;

public interface RequestContext {
    void put(RequestContextKeys key, Object value);

    String get(RequestContextKeys key);

    <T> T get(RequestContextKeys key, Class<T> clazz);

    <T> List<T> getAll(RequestContextKeys key, Class<T> clazz);

    void remove(RequestContextKeys key);

    Boolean containsKey(RequestContextKeys key);

    Map<String, String> getAllValues();

    void clear();

}
