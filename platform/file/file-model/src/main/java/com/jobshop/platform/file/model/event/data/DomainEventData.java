package com.jobshop.platform.file.model.event.data;

import com.jobshop.lib.common.model.event.data.TitleEventData;
import com.jobshop.lib.user.adapter.model.event.data.ModificationEventData;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DomainEventData implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer domainId;
    private TitleEventData title;
    private String baseFolder;
    private String label;
    private Long maxSize;
    private String allowedExtensions;
    private ModificationEventData lastModification;

    public Set<String> getAllowedExtensionsSet() {
        if (allowedExtensions == null || allowedExtensions.isBlank()) {
            return Collections.emptySet();
        }
        return Arrays.stream(allowedExtensions.split(","))
                .map(ext -> ext.trim().toLowerCase(Locale.ROOT))
                .filter(ext -> !ext.isEmpty())
                .collect(Collectors.toSet());
    }
}
