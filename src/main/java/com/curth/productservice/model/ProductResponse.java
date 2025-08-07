package com.curth.productservice.model;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        BigDecimal discount,
        BigDecimal finalPrice,
        String couponCode,
        String isDiscountApplied) {
}
