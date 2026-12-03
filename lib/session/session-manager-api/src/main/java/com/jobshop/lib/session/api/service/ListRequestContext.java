package com.jobshop.lib.session.api.service;


import com.jobshop.lib.session.model.interfaces.RequestContextKeys;

import java.util.List;

public interface ListRequestContext {
    void put(RequestContextKeys key, List<Object> list);

    <T> List<T> getAll(RequestContextKeys key);

    void put(RequestContextKeys key, Integer index, Object value);

    <T> T get(RequestContextKeys key, Integer index);

    Boolean containsKey(RequestContextKeys key);
//
//    void remove(RequestContextKeys key, Integer index);
//    void removeAll(RequestContextKeys key);
//
//    Boolean containsKey(RequestContextKeys key, Integer index);
//
}
