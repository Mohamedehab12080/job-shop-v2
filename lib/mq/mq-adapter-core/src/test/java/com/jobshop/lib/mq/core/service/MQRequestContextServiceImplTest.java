package com.jobshop.lib.mq.core.service;

import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.api.service.RequestContextHandler;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.support.StaticListableBeanFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.jobshop.lib.common.model.enums.AppHeaders.AUTHORIZATION;
import static com.jobshop.lib.common.model.enums.AppHeaders.EVENT_NAME;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MQRequestContextServiceImplTest {

    private final MapRequestContext context = new MapRequestContext();
    private final JWTService jwtService = mock(JWTService.class);
    private final List<Object[]> handlerInputs = new ArrayList<>();
    private final RequestContextHandler storeHandler = new RequestContextHandler() {
        @Override
        public void initializeRestRequestContext(Object... input) {
            fail("not called for an MQ message");
        }

        @Override
        public void initializeMQRequestContext(Object... input) {
            handlerInputs.add(input);
            @SuppressWarnings("unchecked")
            Map<String, Object> headers = (Map<String, Object>) input[0];
            context.put(REQUEST_ID, headers.get("RequestId"));
        }
    };
    private final MQRequestContextServiceImpl service =
            new MQRequestContextServiceImpl(context, jwtService, handlers(storeHandler));

    @Test
    void messageWithoutToken_handlersStillRun() {
        Map<String, Object> headers = Map.of(EVENT_NAME.mqHeader(), "LOGIN_USER", "RequestId", "r-1");

        service.initializeRequestContext(headers);

        assertEquals(1, handlerInputs.size());
        assertSame(headers, handlerInputs.get(0)[0]);
        assertEquals("r-1", context.values.get(REQUEST_ID.label()));
        assertEquals("LOGIN_USER", context.values.get(CURRENT_EVENT_NAME.label()));
        assertFalse(context.values.containsKey(USER_ID.label()));
        verifyNoInteractions(jwtService);
    }

    @Test
    void messageWithToken_userAndHandlerValues() {
        when(jwtService.extractUserName("t")).thenReturn("admin");
        when(jwtService.extractClaim("t", USER_ID.label())).thenReturn(15);
        when(jwtService.extractRoleIds("t")).thenReturn(List.of(1));
        Map<String, Object> headers = Map.of(AUTHORIZATION.mqHeader(), "t", "RequestId", "r-2");

        service.initializeRequestContext(headers);

        assertEquals("admin", context.values.get(USERNAME.label()));
        assertEquals(15L, context.values.get(USER_ID.label()));
        assertEquals("r-2", context.values.get(REQUEST_ID.label()));
    }

    private static ObjectProvider<RequestContextHandler> handlers(RequestContextHandler... handlers) {
        Map<String, Object> beans = new HashMap<>();
        for (int i = 0; i < handlers.length; i++)
            beans.put("handler" + i, handlers[i]);
        return new StaticListableBeanFactory(beans).getBeanProvider(RequestContextHandler.class);
    }

    /** A request context in a map, by key label. */
    private static class MapRequestContext implements RequestContext {
        private final Map<String, Object> values = new HashMap<>();

        @Override
        public void put(RequestContextKeys key, Object value) {
            if (value != null)
                values.put(key.label(), value);
        }

        @Override
        public String get(RequestContextKeys key) {
            Object value = values.get(key.label());
            return value == null ? null : value.toString();
        }

        @Override
        public <T> T get(RequestContextKeys key, Class<T> clazz) {
            return clazz.cast(values.get(key.label()));
        }

        @Override
        public <T> List<T> getAll(RequestContextKeys key, Class<T> clazz) {
            return List.of();
        }

        @Override
        public void remove(RequestContextKeys key) {
            values.remove(key.label());
        }

        @Override
        public Boolean containsKey(RequestContextKeys key) {
            return values.containsKey(key.label());
        }

        @Override
        public Map<String, String> getAllValues() {
            return Map.of();
        }

        @Override
        public void clear() {
            values.clear();
        }
    }
}
