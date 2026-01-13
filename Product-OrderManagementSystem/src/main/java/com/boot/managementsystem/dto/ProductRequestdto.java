package com.boot.managementsystem.dto;

import lombok.NonNull;

public class ProductRequestdto {
    @NonNull
    private String name;
    @NonNull
    private double price;
    @NonNull
    private int quantity;
}
