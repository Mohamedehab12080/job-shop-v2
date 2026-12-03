package com.jobshop.platform.company.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.company.api.repository.CompanyAdminRepository;
import com.jobshop.platform.company.api.repository.CompanyProfileRepository;
import com.jobshop.platform.company.api.service.CompanyService;
import com.jobshop.platform.company.core.mapper.CompanyMapper;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.enums.CompanyErrors;
import com.jobshop.platform.company.model.generated.CompanyProfileVTO;
import com.jobshop.platform.company.model.generated.UpdateCompanyProfileRequest;
import com.jobshop.platform.user.api.service.UserAccountService;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.enums.UserRoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@LogClass
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyAdminRepository companyAdminRepository;
    private final CompanyProfileRepository companyProfileRepository;
    private final UserAccountService userAccountService;
    private final SyncedUserAdapterService syncedUserAdapterService;
    private final CompanyMapper companyMapper;

    @Override
    @Transactional
    public CompanyProfileVTO getMyCompany() {
        CompanyAdmin admin = getOrCreateCompanyAdminForCurrentUser();
        CompanyProfile profile = getOrCreateProfile(admin);
        User user = userAccountService.getUserValidated(admin.getUserId());
        return companyMapper.toCompanyProfileVTO(admin, profile, user);
    }

    @Override
    @Transactional
    public CompanyProfileVTO updateMyCompany(UpdateCompanyProfileRequest request) {
        CompanyAdmin admin = getOrCreateCompanyAdminForCurrentUser();
        CompanyProfile profile = getOrCreateProfile(admin);

        if (request.getCompanyName() != null && !request.getCompanyName().isBlank()) {
            String trimmedName = request.getCompanyName().trim();
            if (companyAdminRepository.existsByCompanyNameIgnoreCaseAndIdNot(trimmedName, admin.getId())) {
                throw new BusinessException(CompanyErrors.COMPANY_NAME_ALREADY_EXISTS, trimmedName);
            }
            admin.setCompanyName(trimmedName);
        }
        if (request.getDescription() != null) {
            admin.setDescription(trimToNull(request.getDescription()));
        }
        admin = companyAdminRepository.update(admin);

        if (request.getWebsite() != null) {
            profile.setWebsite(trimToNull(request.getWebsite()));
        }
        if (request.getIndustry() != null) {
            profile.setIndustry(trimToNull(request.getIndustry()));
        }
        if (request.getHeadquarters() != null) {
            profile.setHeadquarters(trimToNull(request.getHeadquarters()));
        }
        profile = companyProfileRepository.update(profile);

        User user = request.getAddress() != null
                ? userAccountService.updateUserAccount(admin.getUserId(), null, request.getAddress(), null, null)
                : userAccountService.getUserValidated(admin.getUserId());

        return companyMapper.toCompanyProfileVTO(admin, profile, user);
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyProfileVTO getCompanyProfile(Long companyId) {
        CompanyAdmin admin = getCompanyAdminValidated(companyId);
        CompanyProfile profile = companyProfileRepository.selectByCompanyAdminId(admin.getId())
                .orElseGet(() -> CompanyProfile.builder().companyAdmin(admin).build());
        User user = userAccountService.getUserValidated(admin.getUserId());
        return companyMapper.toCompanyProfileVTO(admin, profile, user);
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyAdmin getCompanyAdminValidated(Long companyAdminId) {
        return companyAdminRepository.selectById(companyAdminId)
                .filter(c -> !Boolean.TRUE.equals(c.getSoftDeletion().getIsDeleted()))
                .orElseThrow(() -> new BusinessException(CompanyErrors.COMPANY_NOT_FOUND, companyAdminId));
    }

    @Override
    @Transactional
    public CompanyAdmin getOrCreateCompanyAdminForCurrentUser() {
        Long callerUserId = syncedUserAdapterService.getCurrentUserId();
        return companyAdminRepository.selectByUserId(callerUserId)
                .orElseGet(() -> {
                    User caller = userAccountService.getUserValidated(callerUserId);
                    if (caller.getRole() != UserRoleType.ROLE_ADMIN) {
                        throw new BusinessException(CompanyErrors.COMPANY_ACCESS_DENIED, callerUserId);
                    }
                    String candidateName = caller.getUserName();
                    if (companyAdminRepository.existsByCompanyNameIgnoreCase(candidateName)) {
                        candidateName = candidateName + " #" + caller.getId();
                    }
                    CompanyAdmin created = companyAdminRepository.insert(CompanyAdmin.builder()
                            .userId(caller.getId())
                            .companyName(candidateName)
                            .build());
                    companyProfileRepository.insert(CompanyProfile.builder().companyAdmin(created).build());
                    return created;
                });
    }

    @Override
    @Transactional
    public CompanyProfile getOrCreateProfileByCompanyAdminId(Long companyAdminId) {
        CompanyAdmin admin = getCompanyAdminValidated(companyAdminId);
        return getOrCreateProfile(admin);
    }

    private CompanyProfile getOrCreateProfile(CompanyAdmin admin) {
        return companyProfileRepository.selectByCompanyAdminId(admin.getId())
                .orElseGet(() -> companyProfileRepository.insert(
                        CompanyProfile.builder().companyAdmin(admin).build()));
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
