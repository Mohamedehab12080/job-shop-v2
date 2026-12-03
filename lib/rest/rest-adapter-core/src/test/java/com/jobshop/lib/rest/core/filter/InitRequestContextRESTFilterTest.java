package com.jobshop.lib.rest.core.filter;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.session.api.service.RequestContextHandler;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.support.StaticListableBeanFactory;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;
import static org.junit.jupiter.api.Assertions.*;

class InitRequestContextRESTFilterTest {

    private final MapRequestContext context = new MapRequestContext();

    @Test
    void handlers_addTheirValues_andTheContextIsClearedAfterTheRequest() throws Exception {
        List<Object[]> inputs = new ArrayList<>();
        RequestContextHandler storeHandler = new RequestContextHandler() {
            @Override
            public void initializeRestRequestContext(Object... input) {
                inputs.add(input);
                context.put(REQUEST_ID, ((HttpServletRequest) input[0]).getHeader("Request-Id"));
            }

            @Override
            public void initializeMQRequestContext(Object... input) {
                fail("not called for a REST request");
            }
        };
        InitRequestContextRESTFilter filter = new InitRequestContextRESTFilter(context, handlers(storeHandler));

        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/products");
        request.addHeader("Request-Id", "r-1");
        MockHttpServletResponse response = new MockHttpServletResponse();
        Map<String, Object> seenByController = new HashMap<>();
        MockFilterChain chain = new MockFilterChain(new HttpServlet() {
            @Override
            protected void service(HttpServletRequest req, HttpServletResponse res) {
                seenByController.putAll(context.values);
            }
        });

        filter.doFilter(request, response, chain);

        assertEquals(1, inputs.size());
        assertSame(request, inputs.get(0)[0]);
        assertSame(response, inputs.get(0)[1]);
        assertEquals("r-1", seenByController.get(REQUEST_ID.label()));
        assertEquals("REST", seenByController.get(REQUEST_TYPE.label()));
        assertEquals("/products", seenByController.get(REQUEST_DESTINATION.label()));
        assertTrue(context.values.isEmpty(), "the context is cleared when the request ends");
    }

    @Test
    void noHandler_isFine() throws Exception {
        InitRequestContextRESTFilter filter = new InitRequestContextRESTFilter(context, handlers());

        filter.doFilter(new MockHttpServletRequest("GET", "/products"), new MockHttpServletResponse(),
                new MockFilterChain());

        assertTrue(context.values.isEmpty());
    }

    private static org.springframework.beans.factory.ObjectProvider<RequestContextHandler> handlers(
            RequestContextHandler... handlers) {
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
