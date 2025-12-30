package com.example.test_connection.controller;

import com.example.test_connection.model.Product;
import com.example.test_connection.repo.ProductRepository;
import com.example.test_connection.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping ("/api")
public class ProductController {

    @Autowired
    private ProductServiceImpl service;

    @PostMapping("/add")
    public ResponseEntity<Product> create(
            @ModelAttribute Product product,
            @RequestParam("image") MultipartFile file
    ) throws IOException {
        return service.createProduct(product,file);
    }
}
