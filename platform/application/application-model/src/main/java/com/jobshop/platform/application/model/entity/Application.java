package com.jobshop.platform.application.model.entity;

import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "app_application")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Application implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_seeker_id", nullable = false)
    private Long jobSeekerId;

    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private ApplicationStatus status = ApplicationStatus.PENDING;

    @Column(name = "experience", length = 255)
    private String experience;

    @Column(name = "match_ratio", nullable = false)
    private Double matchRatio;

    @Column(name = "match_percentage", nullable = false)
    private Integer matchPercentage;

    @Column(name = "remained_skills_summary", length = 1000)
    private String remainedSkillsSummary;

    @Column(name = "remained_qualifications_summary", length = 1000)
    private String remainedQualificationsSummary;

    @Column(name = "decided_by_user_id")
    private Long decidedByUserId;

    @Column(name = "decided_on")
    private LocalDateTime decidedOn;

    @Embedded
    @Builder.Default
    private Activation activation = new Activation();

    @Embedded
    @Builder.Default
    private SoftDeletion softDeletion = new SoftDeletion();

    @Embedded
    @Builder.Default
    private CreationAudit creation = new CreationAudit();

    @Embedded
    @Builder.Default
    private ModificationAudit lastModification = new ModificationAudit();
}
