package com.example.service;

import com.example.entity.ProductCategories;
import com.example.repository.ProductCategoriesRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private ProductCategoriesRepo productCategoriesRepo;

    public CategoryService(ProductCategoriesRepo productCategoriesRepo) {
        this.productCategoriesRepo = productCategoriesRepo;
    }

    public List<ProductCategories> findAll() {
        return productCategoriesRepo.findAll();
    }
}
