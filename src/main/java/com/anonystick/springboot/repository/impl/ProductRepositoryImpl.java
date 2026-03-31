package com.anonystick.springboot.repository.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.anonystick.springboot.entity.ProductEntity;
import com.anonystick.springboot.repository.ProductRepository;

@Repository
public class ProductRepositoryImpl implements ProductRepository{

    @Override
    public ProductEntity createProduct(ProductEntity product) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(2l);
        productEntity.setProductName("Tip JAVA ADD");
        productEntity.setProductPrice(new BigDecimal("21.6"));
        return productEntity;
    }

    @Override
    public List<ProductEntity> findAllProducts() {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(2l);
        productEntity.setProductName("Tip JAVA");
        productEntity.setProductPrice(new BigDecimal("21.6"));
        return List.of(productEntity);
    }
    
}
