package com.jobshop.platform.jobseeker.model.entity;

import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "js_job_seeker_cv")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobSeekerCv implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_seeker_id", nullable = false)
    private JobSeeker jobSeeker;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 120)
    private String contentType;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @Column(name = "file_fid", nullable = false, length = 30)
    private String fileFid;

    @Column(name = "ats_score")
    private Integer atsScore;

    @Column(name = "ats_grade", length = 30)
    private String atsGrade;

    @Column(name = "analysis_json", length = 4000)
    private String analysisJson;

    @Column(name = "analyzed_on")
    private LocalDateTime analyzedOn;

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
