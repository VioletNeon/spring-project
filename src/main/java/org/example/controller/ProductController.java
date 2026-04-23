package org.example.controller;

import lombok.RequiredArgsConstructor;

import org.example.dto.ProductDto;
import org.example.service.ProductService;
import org.example.utils.mappers.ProductDtoMapper;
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
    public List<ProductDto> getProductsByUserId(@PathVariable Long userId) {
        return productDtoMapper.toDtoList(productService.getProductsByUserId(userId));
    }
}
