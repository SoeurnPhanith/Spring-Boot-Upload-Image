package com.example.crud_images.controller;

import com.example.crud_images.entity.ImageEntity;
import com.example.crud_images.service.ImageServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
public class ImageController {

    @Autowired
    private ImageServiceImpl imageService;

    @PostMapping
    public ResponseEntity<ImageEntity> uploadImage(
            @ModelAttribute ImageEntity image,
            @RequestParam("images") MultipartFile file
    )throws IOException {
        return imageService.addImage(image, file);
    }

    @GetMapping
    public ResponseEntity<List<ImageEntity>> allImages(){
        return imageService.allImages();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImageEntity> findImageById(@PathVariable Long id){
        return imageService.findImageById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImageEntity> updateImage(
            @ModelAttribute ImageEntity image,
            @PathVariable Long id,
            @RequestParam("images") MultipartFile file
    )throws IOException{
        return imageService.updateImage(image, id, file);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> remove(@PathVariable Long id){
        return imageService.deleteImage(id);
    }
}
