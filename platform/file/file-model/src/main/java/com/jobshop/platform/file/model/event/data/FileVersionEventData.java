package com.jobshop.platform.file.model.event.data;

import com.jobshop.lib.common.model.event.data.EventData;
import com.jobshop.lib.user.adapter.model.event.data.CreationEventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FileVersionEventData implements EventData {
    private static final long serialVersionUID = 1L;

    private Long id;
    private FileEventData file;
    private Integer version;
    private String fidVersion;
    private Long size;
    private String originalFilename;
    private String serverFileName;
    private String serverLocation;
    private CreationEventData creation;

    @Override
    public String getIdentifier() {
        return id != null ? id.toString() : null;
    }
}
