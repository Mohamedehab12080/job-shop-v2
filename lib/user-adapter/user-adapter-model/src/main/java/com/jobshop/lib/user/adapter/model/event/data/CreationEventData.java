package com.jobshop.lib.user.adapter.model.event.data;

import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * The creation audit carried by an event: mirrors the entity's CreationAudit.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreationEventData implements Serializable {

    private static final long serialVersionUID = 1L;

    private LocalDateTime createdOn;

    private LightUserVTO createdBy;
}
