package com.jobshop.platform.company.model.entity;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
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
@Table(name = "cmp_company_field_job")
public class CompanyFieldJob implements CreationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_field_id", nullable = false)
    private CompanyField companyField;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_template_id", nullable = false)
    private JobTemplate jobTemplate;

    @Embedded
    @Builder.Default
    private CreationAudit creation = new CreationAudit();
}
