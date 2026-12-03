package com.jobshop.platform.file.model.entity;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fl_file")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlFile implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "domain_id", nullable = false)
    private FlDomainConfig domain;

    @Column(name = "extension")
    private String extension;

    @Column(name = "fid", nullable = false, unique = true)
    private String fid;

    @Column(name = "entity_id")
    private String entityId;

    @Column(name = "last_version")
    private Integer lastVersion;

    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    private AppLanguages language;

    @Embedded
    private CreationAudit creation;

    @Embedded
    private ModificationAudit lastModification;
}
