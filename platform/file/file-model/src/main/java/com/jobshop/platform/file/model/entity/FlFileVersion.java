package com.jobshop.platform.file.model.entity;

import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fl_file_version")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlFileVersion implements CreationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "file_id", nullable = false)
    private FlFile file;

    @Column(name = "version", nullable = false)
    private Integer version;

    @Column(name = "fid_version")
    private String fidVersion;

    @Column(name = "size", nullable = false)
    private Long size;

    @Column(name = "original_file_name")
    private String originalFilename;

    @Column(name = "server_file_name")
    private String serverFileName;

    @Column(name = "server_location")
    private String serverLocation;

    @Embedded
    private CreationAudit creation;
}
