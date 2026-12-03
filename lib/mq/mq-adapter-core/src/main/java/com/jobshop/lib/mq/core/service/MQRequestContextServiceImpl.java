package com.jobshop.lib.mq.core.service;

import com.jobshop.lib.common.model.enums.AppHeaders;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.mq.api.service.MQRequestContextService;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.api.service.RequestContextHandler;
import org.springframework.beans.factory.ObjectProvider;

import java.util.List;
import java.util.Map;

import static com.jobshop.lib.common.model.enums.AppHeaders.*;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;

@Service
@Slf4j
@AllArgsConstructor
public class MQRequestContextServiceImpl implements MQRequestContextService {
    private final RequestContext context;
    private final JWTService jwtService;
    /** Every RequestContextHandler bean; none is fine (a List would fail the startup when there is none). */
    private final ObjectProvider<RequestContextHandler> handlers;

    @Override
    public void initializeRequestContext(Map<String, Object> headers) {
        context.clear();
        context.put(CURRENT_EVENT_NAME, (String) headers.get(EVENT_NAME.mqHeader()));
        context.put(CURRENT_EVENT_PUBLISHED_ON, headers.get(PUBLISHED_ON.mqHeader()));

        context.put(CURRENT_DOMAIN_ID, headers.get(DOMAIN_ID.mqHeader()));

        context.put(CURRENT_RECEIVED_EVENT_ID,headers.get(RECEIVED_EVENT_ID.mqHeader()));

        AppLanguages lang = AppLanguages.defaultLanguage();
        String defLang = (String) headers.get(ACCEPT_LANGUAGE.mqHeader());
        if (defLang != null) {
            try {
                lang = AppLanguages.valueOf(defLang);
            } catch (IllegalArgumentException e) {
                log.warn("Invalid language in request header: " + headers.get(ACCEPT_LANGUAGE.mqHeader()) +
                        ", setting to default: " + AppLanguages.defaultLanguage());
                lang = AppLanguages.defaultLanguage();
            }
        }
        context.put(REQUEST_LANGUAGE, lang);

        String token = (String) headers.get(AUTHORIZATION.mqHeader());

        if (token != null) {
            context.put(USER_TOKEN, token);
            context.put(BEARER_USER_TOKEN, "Bearer " + token);
            context.put(USERNAME, jwtService.extractUserName(token));
            Long userId = ((Number) jwtService.extractClaim(token, USER_ID.label())).longValue();
            context.put(USER_ID, userId);

            List<Integer> roleIds = jwtService.extractRoleIds(token);
            context.put(ROLES_IDS, roleIds);
        }

        // the business modules' own values (e.g. as-backend's store id), with or without a token
        handlers.orderedStream().forEach(handler -> handler.initializeMQRequestContext(headers));
    }
}
