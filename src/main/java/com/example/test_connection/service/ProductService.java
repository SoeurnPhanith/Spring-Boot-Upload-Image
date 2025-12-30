package com.example.test_connection.service;

import com.example.test_connection.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public interface ProductService {

    ResponseEntity<List<Product>> getAllProducts();

    ResponseEntity<Product> getProductById(Long id);

    ResponseEntity<Product> createProduct(Product product, MultipartFile file)throws IOException;

    ResponseEntity<Product> updateProduct(Long id, Product product, MultipartFile file) throws IOException;

    ResponseEntity<?> deleteProduct(Long id);
}
