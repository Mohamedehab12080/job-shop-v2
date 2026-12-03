package com.jobshop.lib.mq.core.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.common.model.interfaces.Events;
import com.jobshop.lib.mq.api.service.MQEventListenerHandler;
import com.jobshop.lib.mq.api.service.MQListenerService;
import com.jobshop.lib.mq.api.service.MQRequestContextService;
import com.jobshop.lib.session.api.service.RequestContext;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.CURRENT_EVENT_NAME;

@Service
@RequiredArgsConstructor
public class MQListenerServiceImpl implements MQListenerService {
    private final MQRequestContextService mqRequestContextService;
    private final RequestContext requestContext;
    private final List<MQEventListenerHandler<? extends Enum<?>, ? extends EventData>> eventHandlers;

    private final Map<Events, List<MQEventListenerHandler<? extends Enum<?>, ? extends EventData>>> eventHandlerMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        for (MQEventListenerHandler<? extends Enum<?>, ? extends EventData> handler : eventHandlers)
            for (Events event : handler.onEvents())
                eventHandlerMap.computeIfAbsent(event, k -> new java.util.ArrayList<>()).add(handler);
    }

    @Override
    public <EVENT extends Enum<EVENT> & Events, ED extends EventData>
    void listenOnTopic(Map<String, Object> headers, Class<EVENT> eventClass, ED eventData,
                       Class<ED> eventDataClass) throws Exception {
        mqRequestContextService.initializeRequestContext(headers);
        String eventName = requestContext.get(CURRENT_EVENT_NAME);
        EVENT event = Enum.valueOf(eventClass, eventName);

        List<MQEventListenerHandler<? extends Enum<?>, ? extends EventData>> handlers = eventHandlerMap.get(event);
        if (handlers != null) {
            for (MQEventListenerHandler<? extends Enum<?>, ? extends EventData> handler : handlers) {
                @SuppressWarnings("unchecked")
                MQEventListenerHandler<EVENT, ED> typedHandler = (MQEventListenerHandler<EVENT, ED>) handler;
                typedHandler.handleEvent(event, eventData);
            }
        }
    }
}
