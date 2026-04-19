package org.example.service;

import org.example.domain.Product;

import java.util.List;

public interface ProductService {
    Product getProductById(Long productId);

    List<Product> getProductsByUserId(Long userId);
}

