package com.sangram.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sangram.productapi.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
