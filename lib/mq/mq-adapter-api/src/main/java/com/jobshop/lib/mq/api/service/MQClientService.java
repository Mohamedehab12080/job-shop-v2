package com.jobshop.lib.mq.api.service;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.common.model.interfaces.Events;

import java.util.List;

public interface MQClientService {
    void sendTransactionalMessage(Events event, Object message);

    void sendTransactionalMessage(Events event, Object message, Long delayedTime);

    void sendTransactionalMessage(Events event, Object message, Long delayedTime, Boolean clearContext);

    void sendTransactionalMessages(Events event, List<? extends EventData> messages);

    void sendTransactionalMessages(Events event, List<? extends EventData> messages, Long delayedTime);

    void sendMessage(Events event, Object message);

    void sendMessage(Events event, Object message, Long delayedTime);

    void sendMessage(Events event, Object message, Long delayedTime, Boolean clearContext);

    void sendMessages(Events event, List<? extends EventData> messages);

    void sendMessages(Events event, List<? extends EventData> messages, Long delayedTime);
}
