package com.curth.productservice.controller;

import com.curth.productservice.dto.Coupon;
import com.curth.productservice.mapper.ProductMapper;
import com.curth.productservice.model.Product;
import com.curth.productservice.model.ProductRequest;
import com.curth.productservice.model.ProductResponse;
import com.curth.productservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;

@Slf4j
@RestController
@RequestMapping("/productapi")
public class ProductController {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    RestTemplate restTemplate;

    @PostMapping("/product")
    public ProductResponse createProduct(@RequestBody ProductRequest product) {
        String couponServiceUrl = String.format("http://localhost:8083/couponapi/coupon/%s", product.couponCode());
        Coupon coupon = restTemplate.getForObject(couponServiceUrl, Coupon.class);
        log.info("tag: rest call to coupon service: {}", coupon);
        BigDecimal discountedPrice = null;
        if (coupon != null) {
            discountedPrice = product.price().subtract(coupon.discount());
        }
        Product mappedProduct = ProductMapper.mapProductReqToProduct(product, discountedPrice);
        Product saved = productRepository.save(mappedProduct);

        return ProductMapper.mapProductToProductResponse(saved.getId(), product, coupon);
    }

    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable long id) {
        return productRepository.findById(id);
    }
}
