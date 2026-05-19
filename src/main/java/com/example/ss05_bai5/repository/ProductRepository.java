package com.example.ss05_bai5.repository;

import com.example.ss05_bai5.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}