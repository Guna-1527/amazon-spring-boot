package com.ecom.amazon.repository;

import com.ecom.amazon.entity.Category;
import com.ecom.amazon.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);
    Optional<Product> findByProductNameLikeIgnoreCase(String keyword);
}
