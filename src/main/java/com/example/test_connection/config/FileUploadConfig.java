package com.example.test_connection.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class FileUploadConfig {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Bean
    public Path uploadPath() {
        Path path = Paths.get(System.getProperty("user.dir"), uploadDir);
        try {
            if (!Files.exists(path)) {
                Files.createDirectories(path); // create folder if not exists
            }
        } catch (Exception e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
        return path;
    }
}
