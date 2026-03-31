package com.anonystick.springboot.repository;

import com.anonystick.springboot.entity.ProductEntity;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository {
    
    ProductEntity createProduct(ProductEntity product);
    
    List<ProductEntity> findAllProducts();
}
 