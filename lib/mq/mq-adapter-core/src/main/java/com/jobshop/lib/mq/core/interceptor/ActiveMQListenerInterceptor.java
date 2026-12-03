package com.jobshop.lib.mq.core.interceptor;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.activemq.artemis.api.core.ActiveMQException;
import org.apache.activemq.artemis.api.core.Interceptor;
import org.apache.activemq.artemis.api.core.client.ClientMessage;
import org.apache.activemq.artemis.core.client.impl.ClientMessageImpl;
import org.apache.activemq.artemis.core.protocol.core.Packet;
import org.apache.activemq.artemis.core.protocol.core.impl.wireformat.SessionReceiveMessage;
import org.apache.activemq.artemis.spi.core.protocol.RemotingConnection;
import org.springframework.stereotype.Component;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.model.enums.SecurityErrors;
import com.jobshop.lib.security.model.exception.AuthorizationException;
import com.jobshop.lib.session.api.service.RequestContext;

import java.util.HashMap;
import java.util.Map;

import static com.jobshop.lib.common.model.enums.AppHeaders.AUTHORIZATION;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;

@Component
@Slf4j
@RequiredArgsConstructor
public class ActiveMQListenerInterceptor implements Interceptor {

    private final RequestContext requestContext;
    private final JWTService jwtService;

    @Override
    public boolean intercept(Packet packet, RemotingConnection connection) throws ActiveMQException {
        if (packet instanceof SessionReceiveMessage messagePacket && connection.isClient()
                && messagePacket.getMessage().getUserID() != null) {
            ClientMessage message = (ClientMessage) messagePacket.getMessage();
            String messageBody = message.getStringBody();
            String topicName = message.getAddress();
            Map<String, String> headers = new HashMap<>();
            (((ClientMessageImpl) message).getProperties()).getMap().forEach((header, value) -> {
                if (value != null) {
                    headers.put(header, value.toString());
                    log.debug("Header: {} and Value: {}", header, "Authorization".equalsIgnoreCase(header.toString()) ? "<hidden>" : value);
                } else
                    log.debug("Header: " + header + " is null");
            });

            log.debug("Received message from Topic: " + topicName + " with \nBody: " + messageBody);

//            if (!headers.containsKey("Authorization"))
//                throw new AuthorizationException(SecurityErrors.MISSING_TOKEN);

/*
            Object token = headers.get(AUTHORIZATION.mqHeader());

            requestContext.put(USER_TOKEN, token.toString());
            String username = jwtService.extractUserName(token.toString());
            requestContext.put(USERNAME, username);

            Long userId = ((Number) jwtService.extractClaim(token.toString(), USER_ID.label())).longValue();
            requestContext.put(USER_ID, userId);
*/

//            if(messageBody == null){
//                log.error("Message body is null");
//                message.acknowledge();
//                return false;
//            }
        }

        return true;
    }
}
