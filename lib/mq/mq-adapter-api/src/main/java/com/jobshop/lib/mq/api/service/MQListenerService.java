package com.jobshop.lib.mq.api.service;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.common.model.interfaces.Events;

import java.util.Map;

public interface MQListenerService {
    <EVENT extends Enum<EVENT> & Events, ED extends EventData> void listenOnTopic(Map<String, Object> headers, Class<EVENT> eventClass, ED eventData, Class<ED> eventDataClass) throws Exception;
}
