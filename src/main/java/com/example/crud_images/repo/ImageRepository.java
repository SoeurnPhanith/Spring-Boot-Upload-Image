package com.example.crud_images.repo;

import com.example.crud_images.entity.ImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository
        extends JpaRepository<ImageEntity, Long> {
}
