package org.example.utils.mappers;

import org.example.domain.Product;
import org.example.dto.ProductDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductDtoMapper {
    public ProductDto toDto(Product p) {
        if (p == null) return null;

        return new ProductDto(
                p.getId(),
                p.getAccountNumber(),
                p.getBalance(),
                p.getType()
        );
    }

    public List<ProductDto> toDtoList(List<Product> products) {
        if (products == null) {
            return List.of();
        }

        return products.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
