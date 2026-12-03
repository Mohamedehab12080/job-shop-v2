package com.jobshop.platform.post.model.entity;

import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import com.jobshop.platform.post.model.enums.PostState;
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

@Entity
@Table(name = "pst_post")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Post implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_admin_id", nullable = false)
    private Long companyAdminId;

    @Column(name = "company_profile_id", nullable = false)
    private Long companyProfileId;

    @Column(name = "employer_id", nullable = false)
    private Long employerId;

    @Column(name = "title", nullable = false, length = 300)
    private String title;

    @Column(name = "description", length = 2000)
    private String description;

    @Column(name = "job_requirements", length = 2000)
    private String jobRequirements;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "employment_type", length = 100)
    private String employmentType;

    @Column(name = "experience", length = 150)
    private String experience;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false, length = 30)
    @Builder.Default
    private PostState state = PostState.PUBLISHED;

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
