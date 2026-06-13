package com.lms.common.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String storeFile(MultipartFile file, String directory);
    Resource loadFileAsResource(String filePath);
    Resource loadFileAsResource(String fileName, String directory);
    String getFileUrl(String fileName, String directory);
}
