package com.jobshop.lib.session.core.service;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.*;
import static org.junit.jupiter.api.Assertions.*;

class ThreadLocalRequestContextTest {

    private ThreadLocalRequestContext context;
    private StackThreadLocalRequestContext stack;

    @BeforeEach
    void setUp() {
        context = new ThreadLocalRequestContext(new ListThreadLocalRequestContext());
        stack = new StackThreadLocalRequestContext();
    }

    @AfterEach
    void tearDown() {
        context.clear();
        MDC.clear();
    }

    @Test
    void values_areReadBackWithTheirTypes() {
        context.put(USER_ID, 15L);
        context.put(USER_DEF_LANG, AppLanguages.AR);
        context.put(ROLES_IDS, List.of(1, 2));

        assertEquals(15L, context.get(USER_ID, Long.class));
        assertEquals("15", context.get(USER_ID));
        assertEquals(AppLanguages.AR, context.get(USER_DEF_LANG, AppLanguages.class));
        assertEquals(List.of(1, 2), context.getAll(ROLES_IDS, Integer.class));
        assertTrue(context.containsKey(ROLES_IDS));
        assertFalse(context.containsKey(REQUEST_ID));
        assertNull(context.get(REQUEST_ID));
    }

    @Test
    void loggedKeys_areCopiedToTheMdc_secretsAndListsAreNot() {
        context.put(USER_ID, 15L);
        context.put(USERNAME, "admin");
        context.put(REQUEST_TYPE, "REST");
        context.put(REQUEST_DESTINATION, "/users");
        context.put(USER_TOKEN, "secret-token");
        context.put(BEARER_USER_TOKEN, "Bearer secret-token");
        context.put(ROLES_IDS, List.of(1, 2));

        // read by the services' logback patterns: %X{USER_ID} %X{USERNAME} %X{REQUEST_TYPE} %X{REQUEST_DESTINATION}
        assertEquals("15", MDC.get("USER_ID"));
        assertEquals("admin", MDC.get("USERNAME"));
        assertEquals("REST", MDC.get("REQUEST_TYPE"));
        assertEquals("/users", MDC.get("REQUEST_DESTINATION"));
        // never in the logs
        assertNull(MDC.get("USER_TOKEN"));
        assertNull(MDC.get("BEARER_USER_TOKEN"));
        assertNull(MDC.get("ROLES_IDS.size"));
        assertNull(MDC.get("ROLES_IDS[0]"));
        // still in the context
        assertEquals("secret-token", context.get(USER_TOKEN));
    }

    @Test
    void remove_removesFromTheContextAndTheMdc() {
        context.put(USERNAME, "admin");

        context.remove(USERNAME);

        assertFalse(context.containsKey(USERNAME));
        assertNull(MDC.get("USERNAME"));
    }

    @Test
    void clear_removesTheContextButKeepsOtherMdcValues() {
        MDC.put("traceId", "abc"); // written by Micrometer tracing, not by the request context
        context.put(USERNAME, "admin");
        context.put(USER_TOKEN, "secret-token");

        context.clear();

        assertTrue(context.getAllValues().isEmpty());
        assertNull(MDC.get("USERNAME"));
        assertEquals("abc", MDC.get("traceId"));
    }

    @Test
    void eachThread_hasItsOwnContext() {
        context.put(USERNAME, "admin");

        String seenByOtherThread = CompletableFuture.supplyAsync(() -> context.get(USERNAME)).join();

        assertNull(seenByOtherThread);
        assertEquals("admin", context.get(USERNAME));
    }

    /**
     * A service defines its own keys (as as-backend does for the store id): each states whether it is logged;
     * values are typed on read.
     */
    @Getter
    @Accessors(fluent = true)
    @RequiredArgsConstructor
    enum ServiceKeys implements RequestContextKeys {
        BRANCH_ID("Branch Id", Long.class, true),
        API_SECRET("Api Secret", String.class, false);

        private final String title;
        private final Class<?> dataType;
        private final Boolean isLogged;

        @Override
        public Boolean isList() {
            return false;
        }
    }

    @Test
    void serviceDefinedKeys_followTheirIsLogged() {
        context.put(ServiceKeys.BRANCH_ID, 7L);
        context.put(ServiceKeys.API_SECRET, "s3cr3t");

        assertEquals(7L, context.get(ServiceKeys.BRANCH_ID, Long.class));
        assertEquals("7", MDC.get("BRANCH_ID"));
        assertEquals("s3cr3t", context.get(ServiceKeys.API_SECRET));
        assertNull(MDC.get("API_SECRET"));
    }

    @Test
    void listItems_canBeSetAndAppended() {
        ListThreadLocalRequestContext list = new ListThreadLocalRequestContext();
        list.put(ROLES_IDS, 0, 4);
        list.put(ROLES_IDS, 1, 5);
        list.put(ROLES_IDS, 0, 3);

        assertEquals(List.of(3, 5), context.getAll(ROLES_IDS, Integer.class));
        assertEquals(Integer.valueOf(5), list.get(ROLES_IDS, 1));
        assertEquals("[3, 5]", context.getAllValues().get("ROLES_IDS"));
    }

    @Test
    void stack_pushAndPop() {
        stack.pushInStack(CURRENT_EVENT_NAME, "first");
        stack.pushInStack(CURRENT_EVENT_NAME, "second");

        assertEquals("second", stack.getTopFromStack(CURRENT_EVENT_NAME));
        assertEquals("second", MDC.get("CURRENT_EVENT_NAME"));
        assertEquals("second", stack.popFromStack(CURRENT_EVENT_NAME));
        assertEquals("first", stack.getTopFromStack(CURRENT_EVENT_NAME));
        assertEquals("first", stack.popFromStack(CURRENT_EVENT_NAME));
        assertFalse(stack.containsKey(CURRENT_EVENT_NAME));
        assertNull(MDC.get("CURRENT_EVENT_NAME"));
    }
}
