package org.payment.dto;

import org.payment.enums.PaymentStatusEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponseDto(Long id, BigDecimal amount, PaymentStatusEnum status, LocalDateTime createdAt) {}
