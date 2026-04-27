package com.example.service;

import com.example.entity.Products;
import com.example.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Products> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Products saveProduct(Products product) {
        return productRepository.save(product);
    }

    public Products updateProduct(Long id, Products details) {
        return productRepository.findById(id)
                .map(p -> {
                    p.setProductName(details.getProductName());
                    p.setManufacturedDate(details.getManufacturedDate());
                    p.setExpDate(details.getExpDate());
                    p.setPrice(details.getPrice());
                    p.setReorderQuantity(details.getReorderQuantity());
                    p.setProductSqUnit(details.getProductSqUnit());
                    p.setCategory(details.getCategory());
                    p.setUnit(details.getUnit());
                    return productRepository.save(p);
                }).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}