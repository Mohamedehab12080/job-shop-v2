package com.jobshop.platform.matching.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "mch_match_audit")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_seeker_id", nullable = false)
    private Long jobSeekerId;

    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Column(name = "match_ratio", nullable = false)
    private Double matchRatio;

    @Column(name = "match_percentage", nullable = false)
    private Integer matchPercentage;

    @Column(name = "matched_skills", length = 1000)
    private String matchedSkills;

    @Column(name = "remained_skills", length = 1000)
    private String remainedSkills;

    @Column(name = "matched_qualifications", length = 1000)
    private String matchedQualifications;

    @Column(name = "remained_qualifications", length = 1000)
    private String remainedQualifications;

    @Column(name = "eligible", nullable = false)
    private Boolean eligible;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "created_by_id")
    private Long createdById;

    @PrePersist
    void prePersist() {
        if (createdOn == null) {
            createdOn = LocalDateTime.now();
        }
    }
}
