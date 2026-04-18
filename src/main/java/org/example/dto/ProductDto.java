package org.example.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.example.enums.ProductTypeEnum;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    @NotNull
    private Long id;

    @NotNull
    @Size(max = 32)
    private String accountNumber;

    @NotNull
    @Digits(integer = 19, fraction = 2, message = "Invalid balance format")
    @PositiveOrZero(message = "Balance cannot be negative")
    private BigDecimal balance;

    @Override
    public String toString() {
        return "ProductDto{" +
                "id=" + id +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", type=" + type +
                '}';
    }

    @NotNull
    private ProductTypeEnum type;
}
