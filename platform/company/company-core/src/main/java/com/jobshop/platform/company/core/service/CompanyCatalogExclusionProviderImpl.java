package com.jobshop.platform.company.core.service;

import com.jobshop.lib.user.adapter.api.service.SyncedUserAdapterService;
import com.jobshop.platform.catalog.api.spi.CompanyCatalogExclusionProvider;
import com.jobshop.platform.company.api.repository.CompanyAdminRepository;
import com.jobshop.platform.company.api.repository.CompanyFieldRepository;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CompanyCatalogExclusionProviderImpl implements CompanyCatalogExclusionProvider {

    private final SyncedUserAdapterService syncedUserAdapterService;
    private final CompanyAdminRepository companyAdminRepository;
    private final CompanyFieldRepository companyFieldRepository;

    @Override
    @Transactional(readOnly = true)
    public Set<Long> getAssignedFieldIdsForCurrentCompany() {
        Optional<CompanyAdmin> admin = resolveCurrentAdmin();
        if (admin.isEmpty()) {
            return Collections.emptySet();
        }
        return companyFieldRepository.selectByCompanyAdminId(admin.get().getId()).stream()
                .map(cf -> cf.getField().getId())
                .collect(Collectors.toSet());
    }

    @Override
    @Transactional(readOnly = true)
    public Set<Long> getAssignedJobTemplateIdsForCurrentCompany() {
        Optional<CompanyAdmin> admin = resolveCurrentAdmin();
        if (admin.isEmpty()) {
            return Collections.emptySet();
        }
        List<Long> companyFieldIds = companyFieldRepository.selectByCompanyAdminId(admin.get().getId()).stream()
                .map(CompanyField::getId)
                .toList();
        if (companyFieldIds.isEmpty()) {
            return Collections.emptySet();
        }
        return companyFieldRepository.findJobsByCompanyFieldIds(companyFieldIds).stream()
                .map(CompanyFieldJob::getJobTemplate)
                .map(jt -> jt.getId())
                .collect(Collectors.toSet());
    }

    private Optional<CompanyAdmin> resolveCurrentAdmin() {
        Long callerId = syncedUserAdapterService.getCurrentUserId();
        if (callerId == null) {
            return Optional.empty();
        }
        return companyAdminRepository.selectByUserId(callerId);
    }
}
