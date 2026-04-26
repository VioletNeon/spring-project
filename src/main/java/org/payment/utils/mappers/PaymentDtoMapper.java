package org.payment.utils.mappers;

import org.payment.domain.Payment;
import org.payment.dto.PaymentResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PaymentDtoMapper {
    public PaymentResponseDto toDto(Payment p) {
        if (p == null) return null;

        return new PaymentResponseDto(
                p.getId(),
                p.getAmount(),
                p.getStatus(),
                p.getCreatedAt()
        );
    }

    public List<PaymentResponseDto> toDtoList(List<Payment> payments) {
        if (payments == null) {
            return List.of();
        }

        return payments.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
