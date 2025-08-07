package com.curth.productservice.mapper;

import com.curth.productservice.dto.Coupon;
import com.curth.productservice.model.Product;
import com.curth.productservice.model.ProductRequest;
import com.curth.productservice.model.ProductResponse;

import java.math.BigDecimal;

public class ProductMapper {
    public static Product mapProductReqToProduct(ProductRequest productReq, BigDecimal discount) {
        return Product.builder()
                .description(productReq.description())
                .price(discount != null ? discount : productReq.price())
                .name(productReq.name())
                .build();
    }

    public static ProductResponse mapProductToProductResponse(Long id, ProductRequest productReq, Coupon coupon) {
        BigDecimal finalPrice = coupon != null ? productReq.price().subtract(coupon.discount()) : productReq.price();
        return ProductResponse.builder()
                .id(id)
                .description(productReq.description())
                .name(productReq.name())
                .price(productReq.price())
                .discount(coupon != null && coupon.discount() != null ? coupon.discount() : BigDecimal.ZERO)
                .finalPrice(finalPrice)
                .couponCode(productReq.couponCode())
                .isDiscountApplied(coupon != null ? "Yes" : "No")
                .build();
    }
}
