package com.jobshop.lib.mq.api.service;

import java.util.Map;

public interface MQRequestContextService {
    void initializeRequestContext(Map<String, Object> headers);
}
