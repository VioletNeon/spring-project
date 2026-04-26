package org.payment.dto;

import java.math.BigDecimal;

public record ProductResponseDto(Long id, String accountNumber, BigDecimal balance, String type) {}
