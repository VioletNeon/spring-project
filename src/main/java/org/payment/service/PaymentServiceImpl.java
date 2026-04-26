package org.payment.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import org.payment.client.ProductClient;
import org.payment.domain.Payment;
import org.payment.dto.PaymentRequestDto;
import org.payment.dto.PaymentResponseDto;
import org.payment.dto.ProductResponseDto;
import org.payment.enums.PaymentStatusEnum;
import org.payment.exception.ResourceBadRequestException;
import org.payment.exception.ResourceNotFoundException;
import org.payment.exception.ValidationException;
import org.payment.repository.PaymentRepository;
import org.payment.utils.mappers.PaymentDtoMapper;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final ProductClient productClient;
    private final PaymentRepository paymentRepository;
    private final PaymentDtoMapper paymentDtoMapper;

    @Override
    public PaymentResponseDto executePayment(PaymentRequestDto req) {
        var userId = req.userId();
        var productId = req.productId();
        var amount = req.amount();

        if (userId == null || productId == null || amount == null) {
            throw new ResourceBadRequestException("Missing required fields.");
        }

        ProductResponseDto product = getProductById(productId);
        validateAmount(amount, product.balance());

        var savedPayment = createPaymentRecord(userId, productId, amount);

        return paymentDtoMapper.toDto(savedPayment);
    }

    private Payment createPaymentRecord(Long userId, Long productId, BigDecimal amount) {
        Payment payment = new Payment();
        payment.setUserId(userId);
        payment.setProductId(productId);
        payment.setAmount(amount);
        payment.setStatus(PaymentStatusEnum.SUCCESS);

        return paymentRepository.save(payment);
    }

    @Override
    public PaymentResponseDto getPaymentById(Long id) {
        var payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment with id: " + id + " not found"));

        return paymentDtoMapper.toDto(payment);
    }

    @Override
    public List<PaymentResponseDto> getPaymentsByUserId(Long userId) {
        return paymentDtoMapper.toDtoList(paymentRepository.findAllByUserId(userId));
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        var product = productClient.findById(productId);

        if (product == null) {
            throw new ResourceNotFoundException("Product with id: " + productId + " not found");
        }

        return productClient.findById(productId);
    }

    @Override
    public List<ProductResponseDto> getProductsByUserId(Long userId) {
        return productClient.findByUser(userId);
    }

    private void validateAmount(BigDecimal amount, BigDecimal userBalance) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Amount must be more than 0");
        }

        if (userBalance.compareTo(amount) < 0) {
            throw new ValidationException("Insufficient funds");
        }
    }
}
