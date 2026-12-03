package com.jobshop.lib.mq.api.service;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.common.model.interfaces.Events;

import java.util.List;

public interface MQEventListenerHandler<EV extends Events, ED extends EventData> {
    List<EV> onEvents();

    void handleEvent(EV event, ED eventData) throws Exception;
}
