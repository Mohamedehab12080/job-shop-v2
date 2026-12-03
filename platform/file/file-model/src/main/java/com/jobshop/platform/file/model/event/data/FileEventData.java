package com.jobshop.platform.file.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.user.adapter.model.event.data.CreationEventData;
import com.jobshop.lib.user.adapter.model.event.data.ModificationEventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long id;
    private DomainEventData domain;
    private String extension;
    private String fid;
    private String entityId;
    private Integer lastVersion;
    private CreationEventData creation;
    private ModificationEventData lastModification;

    @Override
    public String getIdentifier() {
        return id != null ? id.toString() : null;
    }
}
