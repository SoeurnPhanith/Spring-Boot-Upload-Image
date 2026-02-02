package com.example.crud_images.service;

import com.example.crud_images.entity.ImageEntity;
import com.example.crud_images.entity.Status;
import com.example.crud_images.repo.ImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ImageServiceImpl implements ImageServices{

    @Autowired
    private ImageRepository imageRepository;

    @Autowired
    private Path uploadPath;

    @Override
    public ResponseEntity<ImageEntity> addImage(ImageEntity image, MultipartFile file)
    throws IOException {
        validateImageExtension(file);

        // 1. generate name
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        // 2. save image to folder
        Path filePath = uploadPath.resolve(fileName);
        file.transferTo(filePath.toFile());

        // 3. save image path to db
        String httpPath = "http://localhost:8080";
        image.setImagePath(httpPath + "/images/" + fileName);

        image.setStatus(Status.ACTIVE);

        ImageEntity saved = imageRepository.save(image);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Override
    public ResponseEntity<List<ImageEntity>> allImages() {
        List<ImageEntity> allImage = imageRepository.findAll();
        if(allImage.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok().body(allImage);
    }

    @Override
    public ResponseEntity<ImageEntity> findImageById(Long id) {
        Optional<ImageEntity> find = imageRepository.findById(id);
        if(!find.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        ImageEntity image = find.get();
        return ResponseEntity.ok().body(image) ;
    }

    @Override
    public ResponseEntity<ImageEntity> updateImage(ImageEntity image, Long id, MultipartFile file)throws IOException{
        Optional<ImageEntity> findImage = imageRepository.findById(id);
        if (!findImage.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        ImageEntity existing = findImage.get();

        if(file != null){
            //1. generate name
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            //2. save image to folder (root)
            Path filePath = uploadPath.resolve(fileName);
            file.transferTo(filePath.toFile());

            //3. save image path to db
            String httpPath = "http://localhost:8080";
            existing.setImagePath(httpPath + "/images/" + fileName);
        }
        existing.setStatus(Status.ACTIVE);
        existing.setTitle(image.getTitle());
        ImageEntity updated = imageRepository.save(existing);

        return ResponseEntity.ok(updated);
    }

    @Override
    public ResponseEntity<String> deleteImage(Long id) {
        Optional<ImageEntity> findImage = imageRepository.findById(id);
        if (!findImage.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        ImageEntity change = findImage.get();

        change.setStatus(Status.INACTIVE);
        imageRepository.save(change);
        return ResponseEntity.ok().body("delete success");
    }


    //-----------------------heaper method
    private void validateImageExtension(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Image file is required");
        }

        // extract extension
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename
                .substring(originalFilename.lastIndexOf(".") + 1);

        // enum validation
        if (!ImageExtension.isValid(extension)) {
            throw new RuntimeException(
                    "Only JPG, JPEG, PNG images are allowed"
            );
        }
    }
}
