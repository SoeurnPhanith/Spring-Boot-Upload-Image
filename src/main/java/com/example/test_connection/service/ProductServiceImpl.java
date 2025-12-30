package com.example.test_connection.service;

import com.example.test_connection.model.Product;
import com.example.test_connection.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private Path uploadPath;

    @Override
    public ResponseEntity<List<Product>> getAllProducts() {
        return null;
    }

    @Override
    public ResponseEntity<Product> getProductById(Long id) {
        return null;
    }

    @Override
    public ResponseEntity<Product> createProduct(Product product, MultipartFile file) throws IOException {
        //2. check exists products
        boolean exists = productRepo.existsByName(product.getName());
        if(exists) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        //2.image uploads
        if(file != null){
            //1. generate filename
            String filename = UUID.randomUUID()+ "_" + file.getOriginalFilename();

            //2. save image to folder
            Path filePath = uploadPath.resolve(filename);
            file.transferTo(filePath.toFile());

            //3.save image path
            String httpPath = "http://localhost:8080";
            product.setImagePath(httpPath +"/images/" + filename);
        }

        //3. save to db
        Product saved = productRepo.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Override
    public ResponseEntity<Product> updateProduct(Long id, Product product, MultipartFile file) throws IOException {
        return null;
    }

    @Override
    public ResponseEntity<?> deleteProduct(Long id) {
        return null;
    }
}
