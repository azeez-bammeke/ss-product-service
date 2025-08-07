package com.curth.productservice.model;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.Optional;

@Builder
public record ProductRequest(String name,
                             String description,
                             BigDecimal price,
                             String couponCode) {
}
