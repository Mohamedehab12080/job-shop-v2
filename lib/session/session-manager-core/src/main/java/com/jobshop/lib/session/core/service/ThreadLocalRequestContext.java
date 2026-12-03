package com.jobshop.lib.session.core.service;

import com.jobshop.lib.session.api.service.ListRequestContext;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * The request context kept in {@link RequestContextStore} (a {@link ThreadLocal} of the current thread).
 */
@Service
@RequiredArgsConstructor
public class ThreadLocalRequestContext implements RequestContext {
    private final ListRequestContext listRequestContext;

    @Override
    public void put(RequestContextKeys key, Object value) {
        if (value != null) {
            if (key.isList())
                this.listRequestContext.put(key, new ArrayList<>((Collection<?>) value));
            else
                RequestContextStore.put(key, value);
        }
    }

    @Override
    public String get(RequestContextKeys key) {
        return this.get(key, String.class);
    }

    @Override
    public <T> T get(RequestContextKeys key, Class<T> clazz) {
        if (key.isList())
            throw new IllegalArgumentException("Key " + key.label() + " is a list type");
        return RequestContextStore.get(key, clazz);
    }

    @Override
    public <T> List<T> getAll(RequestContextKeys key, Class<T> clazz) {
        if (!key.isList())
            throw new IllegalArgumentException("Key " + key.label() + " is not a list type");
        return this.listRequestContext.getAll(key);
    }

    @Override
    public void remove(RequestContextKeys key) {
        RequestContextStore.remove(key);
    }

    @Override
    public Boolean containsKey(RequestContextKeys key) {
        return RequestContextStore.containsKey(key);
    }

    @Override
    public Map<String, String> getAllValues() {
        return RequestContextStore.getAll();
    }

    @Override
    public void clear() {
        RequestContextStore.clear();
    }
}
