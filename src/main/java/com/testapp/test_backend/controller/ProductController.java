package com.testapp.test_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

    @GetMapping("/products/{id}")
    public List<Product> getAllProducts(@PathVariable int id) {
        System.out.println("Path parameter is:" + " " + id);
        return service.getAllProduct();
    }

    @PostMapping("/products/add")
    public List<Product> postProduct(@RequestBody Product prod) {
        System.out.println("Newly added product:" + " " + prod);
        return service.getAllProduct();
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product prod) {
        System.out.println("Put this Id:" + " " + id + " " + "with these data:" + " " + prod);
        return service.updateAProduct(id);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
        System.out.println("Delete this Id:" + " " + id);
    }
}
