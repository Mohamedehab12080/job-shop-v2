package com.jobshop.platform.company.model.entity;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = "cmp_employer_profile")
public class EmployerProfile implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employer_id", nullable = false, unique = true)
    private Employer employer;

    @Column(name = "title", length = 150)
    private String title;

    @Column(name = "department", length = 150)
    private String department;

    @Embedded
    @Builder.Default
    private CreationAudit creation = new CreationAudit();

    @Embedded
    @Builder.Default
    private ModificationAudit lastModification = new ModificationAudit();
}
