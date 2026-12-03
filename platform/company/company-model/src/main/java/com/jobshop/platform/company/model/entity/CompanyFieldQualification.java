package com.jobshop.platform.company.model.entity;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.platform.catalog.model.entity.Qualification;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cmp_company_field_qualification")
public class CompanyFieldQualification implements CreationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_field_id", nullable = false)
    private CompanyField companyField;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "qualification_id", nullable = false)
    private Qualification qualification;

    @Embedded
    @Builder.Default
    private CreationAudit creation = new CreationAudit();
}
