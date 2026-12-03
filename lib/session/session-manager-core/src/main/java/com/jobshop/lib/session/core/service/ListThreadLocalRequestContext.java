package com.jobshop.lib.session.core.service;

import com.jobshop.lib.session.api.service.ListRequestContext;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * List values of the request context, kept in {@link RequestContextStore}; never copied to the logs.
 */
@Service
@RequiredArgsConstructor
public class ListThreadLocalRequestContext implements ListRequestContext {

    @Override
    public void put(RequestContextKeys key, List<Object> list) {
        RequestContextStore.putList(key, list);
    }

    @Override
    public <T> List<T> getAll(RequestContextKeys key) {
        return RequestContextStore.getList(key);
    }

    @Override
    public void put(RequestContextKeys key, Integer index, Object value) {
        RequestContextStore.putListItem(key, index, value);
    }

    @Override
    public <T> T get(RequestContextKeys key, Integer index) {
        return RequestContextStore.getListItem(key, index);
    }

    @Override
    public Boolean containsKey(RequestContextKeys key) {
        return RequestContextStore.containsKey(key);
    }
}
