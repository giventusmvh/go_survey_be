package com.gvn.go_survey.service.impl;

import com.gvn.go_survey.entity.FileCategory;
import com.gvn.go_survey.exception.BadRequestException;
import com.gvn.go_survey.exception.NotFoundException;
import com.gvn.go_survey.service.FileStorageService;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("image/jpeg", "image/png");
    private static final long MAX_FILE_SIZE_BYTES = 5L * 1024 * 1024;

    private final Path rootDir;

    public FileStorageServiceImpl(@Value("${app.upload.dir}") String uploadDir) {
        this.rootDir = Paths.get(uploadDir).toAbsolutePath().normalize();
    }

    @PostConstruct
    public void init() {
        try {
            for (FileCategory category : FileCategory.values()) {
                Files.createDirectories(rootDir.resolve(category.folderName()));
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Tidak dapat membuat folder upload.", ex);
        }
    }

    @Override
    public String store(MultipartFile file, FileCategory category) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File tidak boleh kosong.");
        }
        if (!ALLOWED_CONTENT_TYPES.contains(file.getContentType())) {
            throw new BadRequestException("Format file harus JPEG atau PNG.");
        }
        if (file.getSize() > MAX_FILE_SIZE_BYTES) {
            throw new BadRequestException("Ukuran file melebihi batas maksimal 5MB.");
        }

        String extension = file.getContentType().equals("image/png") ? ".png" : ".jpg";
        String filename = UUID.randomUUID() + extension;

        try {
            Path target = rootDir.resolve(category.folderName()).resolve(filename).normalize();
            Files.copy(file.getInputStream(), target);
        } catch (IOException ex) {
            throw new IllegalStateException("Gagal menyimpan file.", ex);
        }

        return category.folderName() + "/" + filename;
    }

    @Override
    public Resource load(String category, String filename) {
        boolean validCategory = List.of(FileCategory.values()).stream()
                .anyMatch(c -> c.folderName().equals(category));
        if (!validCategory || filename.contains("..") || filename.contains("/")) {
            throw new NotFoundException("File tidak ditemukan.");
        }

        Path filePath = rootDir.resolve(category).resolve(filename).normalize();
        if (!filePath.startsWith(rootDir)) {
            throw new NotFoundException("File tidak ditemukan.");
        }

        try {
            Resource resource = new UrlResource(filePath.toUri());
            if (!resource.exists() || !resource.isReadable()) {
                throw new NotFoundException("File tidak ditemukan.");
            }
            return resource;
        } catch (MalformedURLException ex) {
            throw new NotFoundException("File tidak ditemukan.");
        }
    }
}
