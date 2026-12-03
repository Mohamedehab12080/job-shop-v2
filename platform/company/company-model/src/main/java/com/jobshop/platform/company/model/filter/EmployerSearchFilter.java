package com.jobshop.platform.company.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.platform.company.model.enums.CompanyOrderAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployerSearchFilter extends SearchFilter<CompanyOrderAttribute>
        implements ActivationFiltered, SoftDeletionFiltered {

    private Long id;
    private Long userId;
    private Long companyAdminId;
    private Boolean isActive;
    private Boolean isDeleted;
}
