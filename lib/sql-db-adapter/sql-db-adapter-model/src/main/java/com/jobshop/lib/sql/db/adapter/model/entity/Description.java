package com.jobshop.lib.sql.db.adapter.model.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Description {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, Description_.X)
    public static final String ATTRIBUTE_NAME = "description";

    @Basic
    @Column(name = "description_en")
    private String descriptionEn;

    @Basic
    @Column(name = "description_ar")
    private String descriptionAr;
}
