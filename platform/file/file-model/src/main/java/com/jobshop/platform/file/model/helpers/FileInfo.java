package com.jobshop.platform.file.model.helpers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FileInfo {
    private String originalFilename;
    private String extension;
    private long size;
    private String contentType;
    private byte[] content;
}
