package com.curth.productservice.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record Coupon(Long id,
                     String code,
                     String description,
                     BigDecimal discount,
                     String expiryDate) {
}
