package com.jobshop.lib.common.model.event.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * The description carried by an event: mirrors the entity's Description.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DescriptionEventData implements Serializable {

    private static final long serialVersionUID = 1L;

    private String descriptionEn;

    private String descriptionAr;
}
