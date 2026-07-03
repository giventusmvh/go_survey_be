package com.gvn.go_survey.service;

import com.gvn.go_survey.entity.FileCategory;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    String store(MultipartFile file, FileCategory category);

    Resource load(String category, String filename);
}
