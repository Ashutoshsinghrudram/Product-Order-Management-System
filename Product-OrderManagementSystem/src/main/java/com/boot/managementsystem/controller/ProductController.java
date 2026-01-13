package com.boot.managementsystem.controller;

import com.boot.managementsystem.entity.Product;
import com.boot.managementsystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    public List<Product>viewProducts(){
        return productService.getActiveProducts();
    }
}
