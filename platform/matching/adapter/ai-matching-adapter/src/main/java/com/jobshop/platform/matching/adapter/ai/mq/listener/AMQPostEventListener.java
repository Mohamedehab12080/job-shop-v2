package com.jobshop.platform.matching.adapter.ai.mq.listener;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQListenerService;
import com.jobshop.platform.post.model.enums.PostDomains;
import com.jobshop.platform.post.model.enums.PostEvents;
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
public class AMQPostEventListener {

    private final ObjectProvider<MQListenerService> mqListenerServiceProvider;

    @JmsListener(destination = PostDomains.POST_DESTINATION)
    public void listenOnPostTopic(
            @Headers Map<String, Object> headers,
            @Payload EventData eventData
    ) throws Exception {
        MQListenerService listenerService = mqListenerServiceProvider.getIfAvailable();
        if (listenerService != null) {
            listenerService.listenOnTopic(headers, PostEvents.class, eventData, EventData.class);
        }
    }
}
