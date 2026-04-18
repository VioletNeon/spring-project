package org.example.controller;

import lombok.RequiredArgsConstructor;

import org.example.dto.ProductDto;
import org.example.service.ProductService;
import org.example.utils.mappers.ProductDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;
    private final ProductDtoMapper productDtoMapper;

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productDtoMapper.toDto(productService.getProductById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProductDto>> getProductsByUserId(@PathVariable Long userId) {
        List<ProductDto> products = productDtoMapper.toDtoList(productService.getProductsByUserId(userId));

        return ResponseEntity.ok(products);
    }
}
