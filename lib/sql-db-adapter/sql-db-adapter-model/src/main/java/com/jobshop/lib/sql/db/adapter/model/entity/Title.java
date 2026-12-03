package com.jobshop.lib.sql.db.adapter.model.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Title {

    // The name of the attribute that embeds it in an entity, for query paths: path(ATTRIBUTE_NAME, Title_.X)
    public static final String ATTRIBUTE_NAME = "title";

    @Basic
    @Column(name = "title_en")
    private String titleEn;

    @Basic
    @Column(name = "title_ar")
    private String titleAr;

    /**
     * Whether the given titles differ from the current ones, e.g. to check the uniqueness of the title only when it
     * is changed by an update.
     */
    public Boolean isTitleChanged(String titleEn, String titleAr) {
        return !Objects.equals(this.titleEn, titleEn) || !Objects.equals(this.titleAr, titleAr);
    }

    /**
     * Whether the given English title differs from the current one, e.g. to check its uniqueness only when an update
     * changes it.
     */
    public Boolean isTitleEnChanged(String titleEn) {
        return !Objects.equals(this.titleEn, titleEn);
    }

    /**
     * Whether the given Arabic title differs from the current one, e.g. to check its uniqueness only when an update
     * changes it.
     */
    public Boolean isTitleArChanged(String titleAr) {
        return !Objects.equals(this.titleAr, titleAr);
    }
}
