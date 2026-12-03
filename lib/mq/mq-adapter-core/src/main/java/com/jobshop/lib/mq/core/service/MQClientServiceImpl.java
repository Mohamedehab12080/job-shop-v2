package com.jobshop.lib.mq.core.service;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import com.jobshop.lib.common.model.enums.AppHeaders;
import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.common.model.interfaces.Events;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.session.api.service.RequestContext;

import java.time.LocalDateTime;
import java.util.List;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;

@Slf4j
@Service
@AllArgsConstructor
public class MQClientServiceImpl implements MQClientService {
    private final JmsTemplate jms;
    private final RequestContext context;

    private Message setMessageHeaders(Events event, Message message, Boolean clearContext) throws JMSException {
        message.setStringProperty(AppHeaders.EVENT_NAME.mqHeader(), event.name());
        message.setStringProperty(AppHeaders.ACCEPT_LANGUAGE.mqHeader(), this.context.get(REQUEST_LANGUAGE));

        message.setIntProperty(AppHeaders.DOMAIN_ID.mqHeader(), event.domain().id());

        String currentReceivedEventId=this.context.get(CURRENT_RECEIVED_EVENT_ID);
        if(currentReceivedEventId!=null)
            message.setLongProperty(AppHeaders.RECEIVED_EVENT_ID.mqHeader(),Long.parseLong(currentReceivedEventId));

//        if (ThreadContext.get(TRACE_ID) != null)
//            message.setStringProperty(TRACE_ID.mqHeader(), ThreadContext.get(TRACE_ID));

        message.setObjectProperty(AppHeaders.PUBLISHED_ON.mqHeader(), LocalDateTime.now().toString());

        if(!clearContext && this.context.containsKey(USER_TOKEN))
            message.setStringProperty(AppHeaders.AUTHORIZATION.mqHeader(), this.context.get(USER_TOKEN));
        return message;
    }

    @Override
    public void sendTransactionalMessage(Events event, Object body) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        sendMessage(event, body);
                    }
                }
        );
    }

    @Override
    public void sendTransactionalMessage(Events event, Object message, Long delayedTime) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        sendMessage(event, message, delayedTime, false);
                    }
                }
        );
    }

    @Override
    public void sendTransactionalMessage(Events event, Object message, Long delayedTime, Boolean clearContext) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        sendMessage(event, message, delayedTime, clearContext);
                    }
                }
        );
    }

    @Override
    public void sendTransactionalMessages(Events event, List<? extends EventData> messages) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        for (Object message : messages) {
                            sendMessage(event, message);
                        }
                    }
                }
        );
    }

    @Override
    public void sendTransactionalMessages(Events event, List<? extends EventData> messages, Long delayedTime) {
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                        for (Object message : messages) {
                            sendMessage(event, message, delayedTime, false);
                        }
                    }
                }
        );
    }

    @Override
    public void sendMessage(Events event, Object body) {
        this.sendMessage(event, body, null, false);
    }

    @Override
    public void sendMessage(Events event, Object body, Long delayedTime) {
        this.sendMessage(event, body, delayedTime, false);
    }

    @Override
    public void sendMessage(Events event, Object body, Long delayedTime, Boolean clearContext) {
        if (body == null)
            throw new IllegalArgumentException("Cannot send null message on " +
                    "Topic: " + event.domain().destination() + " with Event: " + event.name());

        jms.convertAndSend(event.domain().destination(), body, message -> {
            if (delayedTime != null)
                message.setJMSDeliveryTime(System.currentTimeMillis() + delayedTime);
            return setMessageHeaders(event, message, clearContext);
        });
        log.info("Event {} is published on Topic {} with Payload {}", event, event.domain().destination(), body);

    }

    @Override
    public void sendMessages(Events event, List<? extends EventData> messages) {
        for (Object message : messages)
            sendMessage(event, message);
    }

    @Override
    public void sendMessages(Events event, List<? extends EventData> messages, Long delayedTime) {
        for (Object message : messages)
            sendMessage(event, message, delayedTime, false);
    }
}
