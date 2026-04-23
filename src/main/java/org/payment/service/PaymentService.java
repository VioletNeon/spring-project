package org.payment.service;

import org.payment.dto.PaymentRequestDto;
import org.payment.dto.PaymentResponseDto;
import org.payment.dto.ProductResponseDto;

import java.util.List;

public interface PaymentService {
    PaymentResponseDto executePayment(PaymentRequestDto req);

    PaymentResponseDto getPaymentById(Long id);

    List<PaymentResponseDto> getPaymentsByUserId(Long userId);

    ProductResponseDto getProductById(Long productId);

    List<ProductResponseDto> getProductsByUserId(Long userId);
}
