package com.jobshop.platform.file.proxy.annotation.config;

public class FileProxyConfig {
    public static final String UPLOAD_FILE_PATH = "/api/v1/files/domains/{domainId}/upload";
    public static final String DOWNLOAD_FILE_PATH = "/api/v1/files/{fid}/download";
    public static final String FILE_METADATA_PATH = "/api/v1/files/{fid}";

    private FileProxyConfig() {
    }
}
