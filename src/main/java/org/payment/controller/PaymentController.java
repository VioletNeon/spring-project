package org.payment.controller;

import lombok.RequiredArgsConstructor;

import org.payment.dto.PaymentRequestDto;
import org.payment.dto.PaymentResponseDto;
import org.payment.dto.ProductResponseDto;
import org.payment.service.PaymentService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/execute")
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponseDto execute(@RequestBody PaymentRequestDto paymentRequestDto) {
        return paymentService.executePayment(paymentRequestDto);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponseDto getPayment(@PathVariable Long paymentId) {
        return paymentService.getPaymentById(paymentId);
    }

    @GetMapping("/user/{userId}")
    public List<PaymentResponseDto> getUserPayments(@PathVariable Long userId) {
        return paymentService.getPaymentsByUserId(userId);
    }

    @GetMapping("/product/{productId}")
    public ProductResponseDto getProduct(@PathVariable Long productId) {
        return paymentService.getProductById(productId);
    }

    @GetMapping("/user/{userId}/products")
    public List<ProductResponseDto> getUserProducts(@PathVariable Long userId) {
        return paymentService.getProductsByUserId(userId);
    }
}
