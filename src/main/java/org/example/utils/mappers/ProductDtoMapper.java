package org.example.utils.mappers;

import lombok.NoArgsConstructor;

import org.example.domain.Product;
import org.example.dto.ProductDto;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
public class ProductDtoMapper {
    public static ProductDto toDto(Product p) {
        if (p == null) return null;

        return new ProductDto(
                p.getId(),
                p.getAccountNumber(),
                p.getBalance(),
                p.getType()
        );
    }

    public static List<ProductDto> toDtoList(List<Product> products) {
        if (products == null) {
            return List.of();
        }

        return products.stream()
                .map(ProductDtoMapper::toDto)
                .collect(Collectors.toList());
    }
}
