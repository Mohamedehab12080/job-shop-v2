package com.jobshop.platform.notification.mq.listener;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQListenerService;
import com.jobshop.platform.application.model.enums.ApplicationDomains;
import com.jobshop.platform.application.model.enums.ApplicationEvents;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@LogClass
@RequiredArgsConstructor
public class AMQApplicationEventListener {

    private final ObjectProvider<MQListenerService> mqListenerServiceProvider;

    @JmsListener(destination = ApplicationDomains.APPLICATION_DESTINATION)
    public void listenOnApplicationTopic(
            @Headers Map<String, Object> headers,
            @Payload EventData eventData
    ) throws Exception {
        MQListenerService listenerService = mqListenerServiceProvider.getIfAvailable();
        if (listenerService != null) {
            listenerService.listenOnTopic(headers, ApplicationEvents.class, eventData, EventData.class);
        }
    }
}
