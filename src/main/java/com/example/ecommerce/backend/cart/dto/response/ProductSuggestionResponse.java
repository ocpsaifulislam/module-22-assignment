package com.example.ecommerce.backend.cart.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProductSuggestionResponse {
    private Long id;
    private String name;
    private Double price;
}