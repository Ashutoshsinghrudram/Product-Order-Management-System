package com.boot.managementsystem.dto;

import lombok.NonNull;

public class ProductResponsedto {
    @NonNull
    private Long id;
    @NonNull
    private String name;
    @NonNull
    private double price;
}