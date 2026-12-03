package com.jobshop.platform.notification.mq.listener;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQListenerService;
import com.jobshop.platform.user.model.enums.UserDomains;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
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
public class AMQUserEventListener {
    private final ObjectProvider<MQListenerService> mqListenerServiceProvider;

    @JmsListener(destination = UserDomains.USER_DESTINATION)
    public void listenOnUserTopic(
            @Headers Map<String, Object> headers,
            @Payload UserRegisteredEventData eventData
    ) throws Exception {
        MQListenerService listenerService = mqListenerServiceProvider.getIfAvailable();
        if (listenerService != null) {
            listenerService.listenOnTopic(headers, UserEvents.class, eventData, UserRegisteredEventData.class);
        }
    }

    @JmsListener(destination = UserDomains.AUTH_DESTINATION)
    public void listenOnAuthTopic(
            @Headers Map<String, Object> headers,
            @Payload PasswordResetEventData eventData
    ) throws Exception {
        MQListenerService listenerService = mqListenerServiceProvider.getIfAvailable();
        if (listenerService != null) {
            listenerService.listenOnTopic(headers, UserEvents.class, eventData, PasswordResetEventData.class);
        }
    }
}
