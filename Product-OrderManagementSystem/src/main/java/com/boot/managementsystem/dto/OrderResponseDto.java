package com.boot.managementsystem.dto;

import lombok.NonNull;

import java.time.LocalDateTime;

public class OrderResponseDto {
    @NonNull
    private Long OrderId;
    @NonNull
    private LocalDateTime orderDate;
    @NonNull
    private double totalAmount;
    }
