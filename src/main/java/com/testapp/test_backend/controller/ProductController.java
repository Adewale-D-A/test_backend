package com.testapp.test_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.testapp.test_backend.model.Product;
import com.testapp.test_backend.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/")
    public String home() {
        return "First Java Server";
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return service.getAllProduct();
    }
}
