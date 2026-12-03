package com.jobshop.lib.sql.db.adapter.api.service;

public interface InterceptorService {
    void onInsert(Object... input);

    void onUpdate(Object... input);
}
