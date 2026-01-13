package com.boot.managementsystem.dto;

import lombok.NonNull;

public class CartItemResponseDto {
    @NonNull
    private Long productId;
    @NonNull
    private String productName;
    @NonNull
    private int quantity;
    @NonNull
    private double price;
}
