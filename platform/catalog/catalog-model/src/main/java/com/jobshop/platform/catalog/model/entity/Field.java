package com.jobshop.platform.catalog.model.entity;

import com.jobshop.lib.sql.db.adapter.model.entity.Activation;
import com.jobshop.lib.sql.db.adapter.model.entity.Description;
import com.jobshop.lib.sql.db.adapter.model.entity.SoftDeletion;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit;
import com.jobshop.lib.user.adapter.model.entity.ModificationAudit;
import com.jobshop.lib.user.adapter.model.interfaces.CreationAudited;
import com.jobshop.lib.user.adapter.model.interfaces.ModificationAudited;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "cat_field")
public class Field implements CreationAudited, ModificationAudited {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Embedded
    @Builder.Default
    private Title title = new Title();

    @Embedded
    @Builder.Default
    private Description description = new Description();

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
