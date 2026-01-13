package com.boot.managementsystem.service;

import com.boot.managementsystem.entity.Product;
import com.boot.managementsystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product){
        return productRepository.save(product);
    }
    public List<Product> getActiveProducts(){
        return productRepository.findByActiveTrue();
    }


}
