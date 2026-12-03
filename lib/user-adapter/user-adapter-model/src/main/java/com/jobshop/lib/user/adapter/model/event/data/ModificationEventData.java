package com.jobshop.lib.user.adapter.model.event.data;

import com.jobshop.lib.user.adapter.model.generated.LightUserVTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * The last modification audit carried by an event: mirrors the entity's ModificationAudit.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModificationEventData implements Serializable {

    private static final long serialVersionUID = 1L;

    private LocalDateTime lastModifiedOn;

    private LightUserVTO lastModifiedBy;
}
