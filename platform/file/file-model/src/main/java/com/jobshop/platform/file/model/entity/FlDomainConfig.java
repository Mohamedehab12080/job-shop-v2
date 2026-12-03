package com.jobshop.platform.file.model.entity;

import com.jobshop.lib.service.context.model.entity.SCDomain;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.*;
import lombok.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "fl_domain_config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlDomainConfig implements ModificationAudited {

    @Id
    @Column(name = "domain_id")
    private Integer domainId;

    @MapsId
    @OneToOne
    @JoinColumn(name = "domain_id", insertable = false, updatable = false)
    private SCDomain domain;

    @Column(name = "base_folder")
    private String baseFolder;

    @Column(name = "label")
    private String label;

    @Column(name = "max_size")
    private Long maxSize;

    @Column(name = "allowed_extensions")
    private String allowedExtensions;

    @Embedded
    private ModificationAudit lastModification;

    public Set<String> getAllowedExtensionsSet() {
        if (allowedExtensions == null || allowedExtensions.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(allowedExtensions.split(","))
                .map(ext -> ext.trim().toLowerCase(Locale.ROOT))
                .filter(ext -> !ext.isEmpty())
                .collect(Collectors.toSet());
    }
}
