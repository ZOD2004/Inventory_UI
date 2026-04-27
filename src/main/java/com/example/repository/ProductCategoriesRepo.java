package com.example.repository;

import com.example.entity.ProductCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoriesRepo extends JpaRepository<ProductCategories,Long> {
}
