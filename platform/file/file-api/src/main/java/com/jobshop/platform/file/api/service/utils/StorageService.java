package com.jobshop.platform.file.api.service.utils;

public interface StorageService {
    void write(String folderBase, String fileName, byte[] file);
    byte[] read(String completePath);
    void delete(String filePath);
}
