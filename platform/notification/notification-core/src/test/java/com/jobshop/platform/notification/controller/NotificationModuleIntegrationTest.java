package com.jobshop.platform.notification.controller;

import com.jobshop.lib.common.annotation.imports.ImportCommon;
import com.jobshop.lib.logger.annotation.imports.ImportLogger;
import com.jobshop.lib.rest.annotation.imports.ImportRESTAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapter;
import com.jobshop.lib.security.annotation.imports.ImportSecurityAdapterMock;
import com.jobshop.lib.session.annotation.imports.ImportRequestContext;
import com.jobshop.lib.sql.db.adapter.annotation.ImportSQLDBAdapter;
import com.jobshop.lib.user.adapter.mock.annotation.imports.ImportUserAdapterMock;
import com.jobshop.lib.user.adapter.mock.core.service.MockUsers;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationCore;
import com.jobshop.platform.notification.annotation.imports.ImportNotificationRepository;
import com.jobshop.platform.notification.controller.config.SecurityAPIScopes;
import com.jobshop.platform.notification.model.enums.NotificationType;
import com.jobshop.platform.notification.mq.handler.UserEventMQHandler;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jms.artemis.ArtemisAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = NotificationModuleIntegrationTest.TestApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:ntf_test_db;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.liquibase.change-log=classpath:db/changelog-notification-test.xml",
        "com.jobshop.lib.security.jwt-salt=test-super-secret-jwt-signing-key-at-least-32-bytes",
        "com.jobshop.lib.security.expiration-time-in-hours=24"
})
class NotificationModuleIntegrationTest {

    @SpringBootConfiguration
    @EnableAutoConfiguration(exclude = {ArtemisAutoConfiguration.class})
    @ImportCommon
    @ImportLogger
    @ImportRequestContext
    @ImportRESTAdapter
    @ImportSecurityAdapter
    @ImportSecurityAdapterMock
    @ImportSQLDBAdapter
    @ImportUserAdapterMock
    @ImportNotificationRepository
    @ImportNotificationCore
    static class TestApplication {
    }

    @Autowired private MockMvc mockMvc;
    @Autowired private UserEventMQHandler userEventMQHandler;

    @BeforeAll
    static void assignMockScopes() {
        MockUsers.findByUsername(MockUsers.Usernames.SUPER_ADMIN)
                .ifPresent(u -> u.setScopes(List.of(SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS)));
        MockUsers.findByUsername(MockUsers.Usernames.REQUEST_EMPLOYEE)
                .ifPresent(u -> u.setScopes(List.of(SecurityAPIScopes.SC_READ_OWN_NOTIFICATIONS)));
    }

    @Test
    void inboxIdempotencyAndOwnershipEnforcement() throws Exception {
        // 1. Unauthenticated -> 401 JWT_TOKEN-0005
        mockMvc.perform(get("/api/v1/notifications"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("JWT_TOKEN-0005"));

        // 2. Handle USER_REGISTERED twice -> strictly idempotent (1 notification row)
        UserRegisteredEventData event = UserRegisteredEventData.builder()
                .userId(1L)
                .email("super.admin@jobshop.dev")
                .userName("Super Admin")
                .verificationToken("verify-123")
                .verificationUrl("http://localhost:3000/verify-email?token=verify-123")
                .build();
        userEventMQHandler.handleEvent(UserEvents.USER_REGISTERED, event);
        userEventMQHandler.handleEvent(UserEvents.USER_REGISTERED, event);

        // 3. Super Admin (userId=1) fetches own notifications
        mockMvc.perform(get("/api/v1/notifications")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.unreadCount").value(1))
                .andExpect(jsonPath("$.totalCount").value(1))
                .andExpect(jsonPath("$.notifications[0].eventType").value(NotificationType.ACCOUNT_VERIFICATION.name()));

        // 4. Another user (request.employee, userId=7) cannot mark userId=1's notification -> 403 NOTIFICATION-0002
        mockMvc.perform(patch("/api/v1/notifications/1/read")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.REQUEST_EMPLOYEE))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("NOTIFICATION-0002"));

        // 5. Owner marks read -> unreadCount drops to 0
        mockMvc.perform(patch("/api/v1/notifications/1/read")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isRead").value(true));

        mockMvc.perform(get("/api/v1/notifications?unreadOnly=true")
                        .header("Authorization", "Bearer " + MockUsers.Usernames.SUPER_ADMIN))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.unreadCount").value(0))
                .andExpect(jsonPath("$.totalCount").value(0));
    }
}
