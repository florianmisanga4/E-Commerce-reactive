package com.example.ecommercereactive.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private Long userId;
    private Long addressId;
    private Long productId;
    private Integer quantity;
}