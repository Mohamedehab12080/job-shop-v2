package com.jobshop.platform.company.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.mq.api.service.MQClientService;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.api.repository.EmployerProfileRepository;
import com.jobshop.platform.company.api.repository.EmployerRepository;
import com.jobshop.platform.company.api.service.CompanyFieldService;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.api.service.EmployerService;
import com.jobshop.platform.company.core.mapper.CompanyMapper;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.entity.EmployerProfile;
import com.jobshop.platform.company.model.enums.CompanyErrors;
import com.jobshop.platform.company.model.enums.CompanyEvents;
import com.jobshop.platform.company.model.event.data.EmployerProvisionedEventData;
import com.jobshop.platform.company.model.generated.AssignEmployerFieldsRequest;
import com.jobshop.platform.company.model.generated.CompanyFieldVTO;
import com.jobshop.platform.company.model.generated.CompanyStatusVTO;
import com.jobshop.platform.company.model.generated.EmployerFieldVTO;
import com.jobshop.platform.company.model.generated.EmployerVTO;
import com.jobshop.platform.company.model.generated.ProvisionEmployerRequest;
import com.jobshop.platform.company.model.generated.UpdateEmployerProfileRequest;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserRoleType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@LogClass
@RequiredArgsConstructor
public class EmployerServiceImpl implements EmployerService {

    private final EmployerRepository employerRepository;
    private final EmployerProfileRepository employerProfileRepository;
    private final EmployerFieldRepository employerFieldRepository;
    private final CompanyService companyService;
    private final CompanyFieldService companyFieldService;
    private final UserAccountService userAccountService;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final CompanyMapper companyMapper;
    private final ObjectProvider<MQClientService> mqClientServiceProvider;

    @Override
    @Transactional
    public EmployerVTO provisionEmployer(ProvisionEmployerRequest request) {
        CompanyAdmin admin = companyService.getOrCreateCompanyAdminForCurrentUser();
        List<CompanyField> validatedFields = resolveOwnedCompanyFields(admin.getId(), request.getCompanyFieldIds());

        User user = userAccountService.provisionUser(
                request.getUserName(),
                request.getEmail(),
                request.getPassword(),
                UserRoleType.ROLE_EMPLOYER,
                request.getAddress(),
                request.getContacts()
        );

        Employer employer = employerRepository.insert(Employer.builder()
                .userId(user.getId())
                .companyAdmin(admin)
                .build());

        EmployerProfile profile = employerProfileRepository.insert(EmployerProfile.builder()
                .employer(employer)
                .title(trimToNull(request.getTitle()))
                .department(trimToNull(request.getDepartment()))
                .build());

        List<EmployerField> savedFields = Collections.emptyList();
        if (!validatedFields.isEmpty()) {
            savedFields = employerFieldRepository.replaceForEmployer(
                    employer.getId(),
                    validatedFields.stream()
                            .map(cf -> EmployerField.builder().employer(employer).companyField(cf).build())
                            .toList()
            );
        }

        publishProvisionedEvent(employer, admin, user);
        return buildEmployerVTO(employer, profile, user, savedFields);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployerVTO> getCompanyEmployers(Long companyId) {
        companyService.getCompanyAdminValidated(companyId);
        List<Employer> employers = employerRepository.selectByCompanyAdminId(companyId);
        if (employers.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> employerIds = employers.stream().map(Employer::getId).toList();
        Map<Long, List<EmployerField>> fieldsByEmployer = employerFieldRepository.findByEmployerIds(employerIds).stream()
                .collect(Collectors.groupingBy(ef -> ef.getEmployer().getId()));

        return employers.stream()
                .map(emp -> {
                    EmployerProfile profile = employerProfileRepository.selectByEmployerId(emp.getId()).orElse(null);
                    User user = userAccountService.getUserValidated(emp.getUserId());
                    return buildEmployerVTO(emp, profile, user,
                            fieldsByEmployer.getOrDefault(emp.getId(), Collections.emptyList()));
                })
                .toList();
    }

    @Override
    @Transactional
    public CompanyStatusVTO deleteEmployer(Long employerId) {
        CompanyAdmin admin = companyService.getOrCreateCompanyAdminForCurrentUser();
        Employer employer = getEmployerValidated(employerId);
        assertEmployerOwnedByCompany(employer, admin.getId());

        employerFieldRepository.deleteByEmployerId(employer.getId());
        employer.getActivation().setIsActive(false);
        employer.getSoftDeletion().setIsDeleted(true);
        employerRepository.update(employer);
        userAccountService.softDeleteUser(employer.getUserId());

        return CompanyStatusVTO.builder()
                .status(true)
                .message("Employer deleted successfully")
                .build();
    }

    @Override
    @Transactional
    public List<EmployerFieldVTO> assignEmployerFields(Long employerId, AssignEmployerFieldsRequest request) {
        CompanyAdmin admin = companyService.getOrCreateCompanyAdminForCurrentUser();
        Employer employer = getEmployerValidated(employerId);
        assertEmployerOwnedByCompany(employer, admin.getId());

        List<CompanyField> validatedFields = resolveOwnedCompanyFields(admin.getId(), request.getCompanyFieldIds());
        List<EmployerField> savedFields = employerFieldRepository.replaceForEmployer(
                employer.getId(),
                validatedFields.stream()
                        .map(cf -> EmployerField.builder().employer(employer).companyField(cf).build())
                        .toList()
        );
        return toEmployerFieldVTOs(savedFields);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployerFieldVTO> getEmployerFields(Long employerId) {
        getEmployerValidated(employerId);
        return toEmployerFieldVTOs(employerFieldRepository.findByEmployerId(employerId));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployerVTO getEmployerById(Long employerId) {
        return getEmployerProfile(employerId);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployerVTO getEmployerProfile(Long employerId) {
        Employer employer = getEmployerValidated(employerId);
        EmployerProfile profile = employerProfileRepository.selectByEmployerId(employer.getId()).orElse(null);
        User user = userAccountService.getUserValidated(employer.getUserId());
        List<EmployerField> fields = employerFieldRepository.findByEmployerId(employer.getId());
        return buildEmployerVTO(employer, profile, user, fields);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployerVTO getMyEmployerProfile() {
        Long callerUserId = syncedUserAdapterService.getCurrentUserId();
        Employer employer = getEmployerByUserIdValidated(callerUserId);
        return getEmployerProfile(employer.getId());
    }

    @Override
    @Transactional
    public EmployerVTO updateMyEmployerProfile(UpdateEmployerProfileRequest request) {
        Long callerUserId = syncedUserAdapterService.getCurrentUserId();
        Employer employer = employerRepository.selectByUserId(callerUserId)
                .filter(e -> !Boolean.TRUE.equals(e.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CompanyErrors.EMPLOYER_NOT_FOUND, callerUserId));

        User updatedUser = userAccountService.updateUserAccount(
                employer.getUserId(),
                request.getUserName(),
                request.getAddress(),
                request.getPicture(),
                request.getContacts()
        );

        EmployerProfile profile = employerProfileRepository.selectByEmployerId(employer.getId())
                .orElseGet(() -> EmployerProfile.builder().employer(employer).build());
        if (request.getTitle() != null) {
            profile.setTitle(trimToNull(request.getTitle()));
        }
        if (request.getDepartment() != null) {
            profile.setDepartment(trimToNull(request.getDepartment()));
        }
        profile = profile.getId() == null
                ? employerProfileRepository.insert(profile)
                : employerProfileRepository.update(profile);

        List<EmployerField> fields = employerFieldRepository.findByEmployerId(employer.getId());
        return buildEmployerVTO(employer, profile, updatedUser, fields);
    }

    @Override
    @Transactional(readOnly = true)
    public Employer getEmployerValidated(Long employerId) {
        return employerRepository.selectById(employerId)
                .filter(e -> !Boolean.TRUE.equals(e.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CompanyErrors.EMPLOYER_NOT_FOUND, employerId));
    }

    @Override
    @Transactional(readOnly = true)
    public Employer getEmployerByUserIdValidated(Long userId) {
        return employerRepository.selectByUserId(userId)
                .filter(e -> !Boolean.TRUE.equals(e.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CompanyErrors.EMPLOYER_NOT_FOUND, userId));
    }

    @Override
    @Transactional(readOnly = true)
    public void assertEmployerAuthorizedForCompanyField(Long employerId, Long companyFieldId) {
        if (!employerFieldRepository.existsByEmployerIdAndCompanyFieldId(employerId, companyFieldId)) {
            throw new BusinessException(CompanyErrors.EMPLOYER_FIELD_UNAUTHORIZED, companyFieldId);
        }
    }

    private List<CompanyField> resolveOwnedCompanyFields(Long companyAdminId, Collection<Long> companyFieldIds) {
        if (companyFieldIds == null || companyFieldIds.isEmpty()) {
            return Collections.emptyList();
        }
        Set<Long> uniqueIds = companyFieldIds.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        return uniqueIds.stream()
                .map(id -> {
                    CompanyField cf = companyFieldService.getCompanyFieldValidated(id);
                    if (!cf.getCompanyAdmin().getId().equals(companyAdminId)) {
                        throw new BusinessException(CompanyErrors.COMPANY_ACCESS_DENIED, id);
                    }
                    return cf;
                })
                .toList();
    }

    private void assertEmployerOwnedByCompany(Employer employer, Long companyAdminId) {
        if (!employer.getCompanyAdmin().getId().equals(companyAdminId)) {
            throw new BusinessException(CompanyErrors.COMPANY_ACCESS_DENIED, employer.getId());
        }
    }

    private EmployerVTO buildEmployerVTO(
            Employer employer,
            EmployerProfile profile,
            User user,
            List<EmployerField> employerFields
    ) {
        return companyMapper.toEmployerVTO(employer, profile, user, toEmployerFieldVTOs(employerFields));
    }

    private List<EmployerFieldVTO> toEmployerFieldVTOs(List<EmployerField> employerFields) {
        if (employerFields == null || employerFields.isEmpty()) {
            return Collections.emptyList();
        }
        List<CompanyField> rawFields = employerFields.stream().map(EmployerField::getCompanyField).toList();
        Map<Long, CompanyFieldVTO> vtoByFieldId = companyFieldService.toCompanyFieldVTOs(rawFields).stream()
                .collect(Collectors.toMap(CompanyFieldVTO::getId, Function.identity(), (a, b) -> a));

        return employerFields.stream()
                .map(ef -> companyMapper.toEmployerFieldVTO(ef, vtoByFieldId.get(ef.getCompanyField().getId())))
                .toList();
    }

    private void publishProvisionedEvent(Employer employer, CompanyAdmin admin, User user) {
        MQClientService mq = mqClientServiceProvider.getIfAvailable();
        if (mq == null) {
            log.debug("MQClientService not registered; skipping publication for {}", CompanyEvents.EMPLOYER_PROVISIONED);
            return;
        }
        mq.sendTransactionalMessage(
                CompanyEvents.EMPLOYER_PROVISIONED,
                EmployerProvisionedEventData.builder()
                        .employerId(employer.getId())
                        .employerUserId(user.getId())
                        .companyAdminId(admin.getId())
                        .companyName(admin.getCompanyName())
                        .email(user.getEmail())
                        .userName(user.getUserName())
                        .build()
        );
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
