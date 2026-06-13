package com.lms.common.service;

import com.lms.common.exception.FileStorageException;
import com.lms.common.exception.ResourceNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    private Path fileStorageLocation;

    @PostConstruct
    public void init() {
        this.fileStorageLocation = Paths.get(uploadDir)
                .toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new FileStorageException("Could not create the directory where the uploaded files will be stored.", ex);
        }
    }

    @Override
    public String storeFile(MultipartFile file, String directory) {
        String originalFileName = Objects.requireNonNullElse(file.getOriginalFilename(), "file");
        originalFileName = StringUtils.cleanPath(originalFileName);

        try {
            if (originalFileName.contains("..")) {
                throw new FileStorageException("Filename contains invalid path sequence " + originalFileName);
            }

            Path targetLocation = this.fileStorageLocation.resolve(directory);
            Files.createDirectories(targetLocation);

            String fileExtension = getFileExtension(originalFileName);
            String newFileName = UUID.randomUUID().toString() + (fileExtension != null ? "." + fileExtension : "");

            Path targetFile = targetLocation.resolve(newFileName);
            Files.copy(file.getInputStream(), targetFile, StandardCopyOption.REPLACE_EXISTING);

            return directory + "/" + newFileName;
        } catch (IOException ex) {
            throw new FileStorageException("Could not store file " + originalFileName + ". Please try again!", ex);
        }
    }

    @Override
    public Resource loadFileAsResource(String filePath) {
        try {
            String cleanFilePath = StringUtils.cleanPath(filePath == null ? "" : filePath);
            while (cleanFilePath.startsWith("/")) {
                cleanFilePath = cleanFilePath.substring(1);
            }
            if (cleanFilePath.startsWith("api/files/")) {
                cleanFilePath = cleanFilePath.substring("api/files/".length());
            } else if (cleanFilePath.startsWith("files/")) {
                cleanFilePath = cleanFilePath.substring("files/".length());
            }
            if (!StringUtils.hasText(cleanFilePath) || cleanFilePath.contains("..")) {
                throw new FileStorageException("Invalid file path");
            }

            Path file = this.fileStorageLocation.resolve(cleanFilePath).normalize();
            return loadFileFromPath(file, cleanFilePath);
        } catch (ResourceNotFoundException | FileStorageException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new FileStorageException("Could not read file " + filePath, ex);
        }
    }

    @Override
    public Resource loadFileAsResource(String fileName, String directory) {
        try {
            String cleanDirectory = StringUtils.cleanPath(directory);
            String cleanFileName = StringUtils.cleanPath(fileName);
            if (cleanDirectory.contains("..") || cleanFileName.contains("..") || cleanFileName.contains("/")) {
                throw new FileStorageException("Invalid file path");
            }

            Path filePath = this.fileStorageLocation.resolve(cleanDirectory).resolve(cleanFileName).normalize();
            return loadFileFromPath(filePath, cleanDirectory + "/" + cleanFileName);
        } catch (ResourceNotFoundException | FileStorageException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new FileStorageException("Could not read file " + fileName, ex);
        }
    }

    @Override
    public String getFileUrl(String fileName, String directory) {
        return "/api/files/" + directory + "/" + fileName;
    }

    private Resource loadFileFromPath(Path filePath, String displayPath) throws IOException {
        if (!filePath.startsWith(this.fileStorageLocation) || !Files.isRegularFile(filePath) || !Files.isReadable(filePath)) {
            throw new ResourceNotFoundException("File not found: " + displayPath
                    + " (looked in " + filePath + ")");
        }

        Resource resource = new UrlResource(filePath.toUri());
        if (resource.exists() && resource.isReadable()) {
            return resource;
        }
        throw new ResourceNotFoundException("File not readable: " + displayPath
                + " (looked in " + filePath + ")");
    }

    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < fileName.length() - 1) {
            return fileName.substring(lastDotIndex + 1);
        }
        return null;
    }
}
