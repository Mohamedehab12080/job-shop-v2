package com.jobshop.lib.common.model.event.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * The title carried by an event: mirrors the entity's Title.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TitleEventData implements Serializable {

    private static final long serialVersionUID = 1L;

    private String titleEn;

    private String titleAr;
}
