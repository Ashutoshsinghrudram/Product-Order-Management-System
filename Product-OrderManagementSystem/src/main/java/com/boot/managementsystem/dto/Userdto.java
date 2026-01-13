package com.boot.managementsystem.dto;

import jakarta.persistence.Table;
import lombok.NonNull;


public class Userdto {
    @NonNull
    private Long id;
    @NonNull
    private String username;
    @NonNull
    private String role;
}
