package com.boot.managementsystem.controller;

import com.boot.managementsystem.entity.Product;
import com.boot.managementsystem.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/products")
public class AdminProductController {
    @Autowired
    private ProductService productService;
    @PostMapping
    public Product addProduct(@RequestBody @Validated Product product){
        return productService.addProduct(product);
    }
}

