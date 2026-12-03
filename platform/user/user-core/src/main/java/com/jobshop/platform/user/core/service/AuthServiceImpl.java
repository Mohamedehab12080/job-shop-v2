package com.jobshop.platform.user.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.security.api.service.JWTService;
import com.jobshop.lib.security.api.service.SecurityService;
import com.jobshop.platform.user.annotation.config.UserConfig;
import com.jobshop.platform.user.api.repository.PasswordResetTokenRepository;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.api.repository.VerificationTokenRepository;
import com.jobshop.platform.user.api.service.AuthService;
import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.entity.VerificationToken;
import com.jobshop.platform.user.model.enums.UserErrors;
import com.jobshop.platform.user.model.enums.UserEvents;
import com.jobshop.platform.user.model.enums.UserRoleType;
import com.jobshop.platform.user.model.event.data.PasswordResetEventData;
import com.jobshop.platform.user.model.event.data.UserRegisteredEventData;
import com.jobshop.platform.user.model.generated.AuthResponseVTO;
import com.jobshop.platform.user.model.generated.PasswordResetConfirmRequest;
import com.jobshop.platform.user.model.generated.SigninRequest;
import com.jobshop.platform.user.model.generated.SignupCompanyRequest;
import com.jobshop.platform.user.model.generated.SignupJobSeekerRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.ROLES_IDS;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USERNAME;
import static com.jobshop.lib.session.model.enums.CommonRequestContextKeys.USER_ID;

@Slf4j
@Service
@LogClass
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private static final String CLAIM_ROLES = "roles";
    private static final String CLAIM_SCOPES = "scopes";
    private static final String CLAIM_PURPOSE = "purpose";
    private static final String PURPOSE_SESSION = "SESSION";
    private static final String PURPOSE_PASSWORD_RESET = "PASSWORD_RESET";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final VerificationTokenRepository verificationTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final LocationService locationService;
    private final SecurityService securityService;
    private final JWTService jwtService;
    private final UserConfig userConfig;
    private final ObjectProvider<MQClientService> mqClientServiceProvider;

    @Override
    @Transactional
    public AuthResponseVTO signupJobSeeker(SignupJobSeekerRequest request) {
        return registerUser(
                request.getEmail(),
                request.getUserName(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName(),
                request.getAddress(),
                request.getGender(),
                request.getPicture(),
                request.getContacts(),
                UserRoleType.ROLE_JOB_SEEKER
        );
    }

    @Override
    @Transactional
    public AuthResponseVTO signupCompany(SignupCompanyRequest request) {
        return registerUser(
                request.getEmail(),
                request.getUserName(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName(),
                request.getAddress(),
                request.getGender(),
                request.getPicture(),
                request.getContacts(),
                UserRoleType.ROLE_ADMIN
        );
    }

    private AuthResponseVTO registerUser(
            String rawEmail,
            String userName,
            String rawPassword,
            String firstName,
            String lastName,
            String address,
            String gender,
            String picture,
            List<String> contacts,
            UserRoleType roleType
    ) {
        String email = rawEmail.trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new BusinessException(UserErrors.EMAIL_ALREADY_REGISTERED, email);
        }

        locationService.ensureLocationExists(address);
        UsrRole roleEntity = roleRepository.selectById(roleType.getRoleId())
                .orElseThrow(() -> new IllegalStateException("Seeded role missing: " + roleType));

        User user = User.builder()
                .email(email)
                .userName(userName.trim())
                .firstName(firstName != null ? firstName.trim() : userName.trim())
                .lastName(lastName != null ? lastName.trim() : null)
                .passwordHash(securityService.encryptPassword(rawPassword))
                .role(roleType)
                .roleEntity(roleEntity)
                .address(address != null && !address.isBlank() ? address.trim() : null)
                .gender(gender)
                .picture(picture)
                .contacts(contacts != null ? new ArrayList<>(contacts) : new ArrayList<>())
                .isEnabled(true)
                .build();

        User saved = userRepository.insert(user);

        String verifCode = UUID.randomUUID().toString();
        LocalDateTime now = LocalDateTime.now();
        VerificationToken verificationToken = VerificationToken.builder()
                .token(verifCode)
                .user(saved)
                .createdOn(now)
                .expiresOn(now.plusHours(userConfig.getEmailVerificationExpirationHours()))
                .build();
        verificationTokenRepository.insert(verificationToken);

        List<String> scopes = roleRepository.selectScopeIdsByRoleId(roleType.getRoleId());
        String jwt = mintSessionToken(saved, scopes);

        publishTransactional(UserEvents.USER_REGISTERED, UserRegisteredEventData.builder()
                .userId(saved.getId())
                .email(saved.getEmail())
                .userName(saved.getUserName())
                .role(saved.getRole().name())
                .verificationToken(verifCode)
                .verificationUrl(userConfig.getFrontendBaseUrl() + "/verify-email?token=" + verifCode)
                .build());

        return AuthResponseVTO.builder()
                .token(jwt)
                .userId(saved.getId())
                .email(saved.getEmail())
                .userName(saved.getUserName())
                .role(saved.getRole().name())
                .scopes(scopes)
                .status(true)
                .message("Registration successful")
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponseVTO signin(SigninRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        User user = userRepository.selectByEmail(email)
                .orElseThrow(() -> new BusinessException(UserErrors.INVALID_CREDENTIALS));

        boolean deleted = user.getSoftDeletion() != null && Boolean.TRUE.equals(user.getSoftDeletion().getIsDeleted());
        if (deleted || !Boolean.TRUE.equals(user.getIsEnabled())) {
            throw new BusinessException(UserErrors.ACCOUNT_DISABLED);
        }

        if (!Boolean.TRUE.equals(securityService.comparePasswords(request.getPassword(), user.getPasswordHash()))) {
            throw new BusinessException(UserErrors.INVALID_CREDENTIALS);
        }

        List<String> scopes = roleRepository.selectScopeIdsByRoleId(user.getRole().getRoleId());
        String jwt = mintSessionToken(user, scopes);

        return AuthResponseVTO.builder()
                .token(jwt)
                .userId(user.getId())
                .email(user.getEmail())
                .userName(user.getUserName())
                .role(user.getRole().name())
                .scopes(scopes)
                .status(true)
                .message("Login successful")
                .build();
    }

    @Override
    @Transactional
    public void verifyEmail(String token) {
        VerificationToken verificationToken = verificationTokenRepository.selectByToken(token)
                .orElseThrow(() -> new BusinessException(UserErrors.INVALID_VERIFICATION_TOKEN));

        LocalDateTime now = LocalDateTime.now();
        if (verificationToken.getUsedOn() != null || verificationToken.getExpiresOn().isBefore(now)) {
            throw new BusinessException(UserErrors.INVALID_VERIFICATION_TOKEN);
        }

        verificationToken.setUsedOn(now);
        verificationTokenRepository.update(verificationToken);

        User user = verificationToken.getUser();
        user.setIsEnabled(true);
        userRepository.update(user);
    }

    @Override
    @Transactional
    public void requestPasswordReset(String rawEmail) {
        String email = rawEmail.trim().toLowerCase();
        User user = userRepository.selectByEmail(email)
                .orElseThrow(() -> new BusinessException(UserErrors.USER_NOT_FOUND, email));

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiresOn = now.plusMinutes(userConfig.getPasswordResetExpirationMinutes());

        Map<String, Object> claims = new HashMap<>();
        claims.put(USER_ID.label(), user.getId());
        claims.put(USERNAME.label(), user.getEmail());
        claims.put(CLAIM_PURPOSE, PURPOSE_PASSWORD_RESET);
        claims.put("nonce", UUID.randomUUID().toString());
        String resetToken = jwtService.generateToken(user.getEmail(), claims);

        PasswordResetToken tokenEntity = PasswordResetToken.builder()
                .token(resetToken)
                .user(user)
                .createdOn(now)
                .expiresOn(expiresOn)
                .build();
        passwordResetTokenRepository.insert(tokenEntity);

        publishTransactional(UserEvents.PASSWORD_RESET_REQUESTED, PasswordResetEventData.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .userName(user.getUserName())
                .resetToken(resetToken)
                .resetUrl(userConfig.getFrontendBaseUrl() + "/reset-password?token=" + resetToken)
                .expiresOn(expiresOn)
                .build());
    }

    @Override
    @Transactional
    public void confirmPasswordReset(PasswordResetConfirmRequest request) {
        PasswordResetToken tokenEntity = passwordResetTokenRepository.selectByToken(request.getToken())
                .orElseThrow(() -> new BusinessException(UserErrors.INVALID_RESET_TOKEN));

        LocalDateTime now = LocalDateTime.now();
        if (tokenEntity.getUsedOn() != null || tokenEntity.getExpiresOn().isBefore(now)) {
            throw new BusinessException(UserErrors.INVALID_RESET_TOKEN);
        }

        try {
            Object purpose = jwtService.extractClaim(request.getToken(), CLAIM_PURPOSE);
            String subject = jwtService.extractUserName(request.getToken());
            if (!PURPOSE_PASSWORD_RESET.equals(purpose)
                    || subject == null
                    || !subject.equalsIgnoreCase(tokenEntity.getUser().getEmail())) {
                throw new BusinessException(UserErrors.INVALID_RESET_TOKEN);
            }
        } catch (BusinessException ex) {
            throw ex;
        } catch (RuntimeException ex) {
            throw new BusinessException(UserErrors.INVALID_RESET_TOKEN);
        }

        tokenEntity.setUsedOn(now);
        passwordResetTokenRepository.update(tokenEntity);

        User user = tokenEntity.getUser();
        user.setPasswordHash(securityService.encryptPassword(request.getNewPassword()));
        userRepository.update(user);
    }

    private String mintSessionToken(User user, List<String> scopes) {
        Map<String, Object> claims = new HashMap<>();
        claims.put(USER_ID.label(), user.getId());
        claims.put(ROLES_IDS.label(), List.of(user.getRole().getRoleId()));
        claims.put(USERNAME.label(), user.getEmail());
        claims.put(CLAIM_ROLES, List.of(user.getRole().name()));
        claims.put(CLAIM_SCOPES, scopes);
        claims.put(CLAIM_PURPOSE, PURPOSE_SESSION);
        return jwtService.generateToken(user.getEmail(), claims);
    }

    private void publishTransactional(UserEvents event, Object payload) {
        MQClientService mqClientService = mqClientServiceProvider.getIfAvailable();
        if (mqClientService == null) {
            log.debug("MQClientService not registered; skipping publication for event {}", event.name());
            return;
        }
        mqClientService.sendTransactionalMessage(event, payload);
    }
}
