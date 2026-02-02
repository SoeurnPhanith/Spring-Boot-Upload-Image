package com.example.crud_images.service;

import com.example.crud_images.entity.ImageEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public interface ImageServices {

    ResponseEntity<ImageEntity> addImage(ImageEntity image, MultipartFile file) throws IOException;
    ResponseEntity<List<ImageEntity>> allImages();
    ResponseEntity<ImageEntity> findImageById(Long id);
    ResponseEntity<ImageEntity> updateImage(ImageEntity image, Long id, MultipartFile file) throws IOException;
    ResponseEntity<String> deleteImage(Long id);

}
