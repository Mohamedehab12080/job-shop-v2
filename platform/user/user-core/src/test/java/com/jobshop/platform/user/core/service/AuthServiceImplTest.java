package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.api.service.SecurityService;
import com.jobshop.platform.user.annotation.config.UserConfig;
import com.jobshop.platform.user.api.repository.PasswordResetTokenRepository;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.api.repository.VerificationTokenRepository;
import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.model.generated.AuthResponseVTO;
import com.jobshop.platform.user.model.generated.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.enums.UserErrors;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.enums.UserRoleType;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.ObjectProvider;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private VerificationTokenRepository verificationTokenRepository;
    @Mock private PasswordResetTokenRepository passwordResetTokenRepository;
    @Mock private LocationService locationService;
    @Mock private SecurityService securityService;
    @Mock private JWTService jwtService;
    @Mock private ObjectProvider<MQClientService> mqProvider;
    @Mock private MQClientService mqClientService;

    private UserConfig userConfig;
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        userConfig = new UserConfig();
        userConfig.setPasswordResetExpirationMinutes(60);
        userConfig.setEmailVerificationExpirationHours(24);
        userConfig.setFrontendBaseUrl("http://localhost:3000");

        lenient().when(mqProvider.getIfAvailable()).thenReturn(mqClientService);

        authService = new AuthServiceImpl(
                userRepository,
                roleRepository,
                verificationTokenRepository,
                passwordResetTokenRepository,
                locationService,
                securityService,
                jwtService,
                userConfig,
                mqProvider
        );
    }

    @Test
    void signupJobSeeker_persistsUserMintsJwtAndPublishesUserRegisteredEvent() {
        SignupJobSeekerRequest req = SignupJobSeekerRequest.builder()
                .userName("Alice Seeker")
                .email("Alice@Example.com")
                .password("Secret123!")
                .address("Cairo")
                .build();

        when(userRepository.existsByEmail("alice@example.com")).thenReturn(false);
        when(roleRepository.selectById(UserRoleType.ROLE_JOB_SEEKER.getRoleId()))
                .thenReturn(Optional.of(UsrRole.builder().id(3).roleName("ROLE_JOB_SEEKER").build()));
        when(securityService.encryptPassword("Secret123!")).thenReturn("hashed-pw");
        when(userRepository.insert(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(42L);
            return u;
        });
        when(roleRepository.selectScopeIdsByRoleId(3)).thenReturn(List.of("210001", "210002", "210003"));
        when(jwtService.generateToken(eq("alice@example.com"), anyMap())).thenReturn("jwt-token");

        AuthResponseVTO response = authService.signupJobSeeker(req);

        assertTrue(Boolean.TRUE.equals(response.getStatus()));
        assertEquals(42L, response.getUserId());
        assertEquals("jwt-token", response.getToken());
        assertEquals("ROLE_JOB_SEEKER", response.getRole());

        verify(locationService).ensureLocationExists("Cairo");
        verify(verificationTokenRepository).insert(any());

        ArgumentCaptor<UserRegisteredEventData> eventCaptor = ArgumentCaptor.forClass(UserRegisteredEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(UserEvents.USER_REGISTERED), eventCaptor.capture());
        assertEquals("alice@example.com", eventCaptor.getValue().getEmail());
        assertTrue(eventCaptor.getValue().getVerificationUrl().contains("/verify-email?token="));
    }

    @Test
    void signupJobSeeker_duplicateEmailThrows409() {
        when(userRepository.existsByEmail("alice@example.com")).thenReturn(true);

        BusinessException ex = assertThrows(BusinessException.class, () ->
                authService.signupJobSeeker(SignupJobSeekerRequest.builder()
                        .userName("Alice")
                        .email("alice@example.com")
                        .password("Secret123!")
                        .build()));

        assertEquals(UserErrors.EMAIL_ALREADY_REGISTERED, ex.getError());
        assertEquals(409, ex.getError().httpStatusCode());
    }

    @Test
    void signin_wrongPasswordThrows401() {
        User user = User.builder()
                .id(10L)
                .email("bob@example.com")
                .passwordHash("hashed")
                .role(UserRoleType.ROLE_EMPLOYER)
                .isEnabled(true)
                .build();

        when(userRepository.selectByEmail("bob@example.com")).thenReturn(Optional.of(user));
        when(securityService.comparePasswords("wrong", "hashed")).thenReturn(false);

        BusinessException ex = assertThrows(BusinessException.class, () ->
                authService.signin(SigninRequest.builder().email("bob@example.com").password("wrong").build()));

        assertEquals(UserErrors.INVALID_CREDENTIALS, ex.getError());
        assertEquals(401, ex.getError().httpStatusCode());
    }

    @Test
    void passwordResetLifecycle_publishesResetEventAndRejectsReuse() {
        User user = User.builder()
                .id(15L)
                .userName("Bob")
                .email("bob@example.com")
                .passwordHash("old-hash")
                .role(UserRoleType.ROLE_EMPLOYER)
                .isEnabled(true)
                .build();

        when(userRepository.selectByEmail("bob@example.com")).thenReturn(Optional.of(user));
        when(jwtService.generateToken(eq("bob@example.com"), anyMap())).thenReturn("reset-jwt");

        authService.requestPasswordReset("bob@example.com");

        ArgumentCaptor<PasswordResetEventData> resetEventCaptor = ArgumentCaptor.forClass(PasswordResetEventData.class);
        verify(mqClientService).sendTransactionalMessage(eq(UserEvents.PASSWORD_RESET_REQUESTED), resetEventCaptor.capture());
        assertEquals("reset-jwt", resetEventCaptor.getValue().getResetToken());
        assertTrue(resetEventCaptor.getValue().getResetUrl().contains("token=reset-jwt"));

        PasswordResetToken stored = PasswordResetToken.builder()
                .id(1L)
                .token("reset-jwt")
                .user(user)
                .createdOn(LocalDateTime.now())
                .expiresOn(LocalDateTime.now().plusHours(1))
                .build();
        when(passwordResetTokenRepository.selectByToken("reset-jwt")).thenReturn(Optional.of(stored));
        when(jwtService.extractClaim("reset-jwt", "purpose")).thenReturn("PASSWORD_RESET");
        when(jwtService.extractUserName("reset-jwt")).thenReturn("bob@example.com");
        when(securityService.encryptPassword("NewPass99!")).thenReturn("new-hash");

        authService.confirmPasswordReset(PasswordResetConfirmRequest.builder()
                .token("reset-jwt")
                .newPassword("NewPass99!")
                .build());

        assertEquals("new-hash", user.getPasswordHash());
        assertNotNull(stored.getUsedOn());

        BusinessException reuseEx = assertThrows(BusinessException.class, () ->
                authService.confirmPasswordReset(PasswordResetConfirmRequest.builder()
                        .token("reset-jwt")
                        .newPassword("Another1!")
                        .build()));
        assertEquals(UserErrors.INVALID_RESET_TOKEN, reuseEx.getError());
    }
}
