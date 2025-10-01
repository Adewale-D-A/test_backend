package com.testapp.test_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.testapp.test_backend.model.Product;
import com.testapp.test_backend.service.ProductService;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/")
    public String home() {
        return "First Java Server";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(@RequestParam String search) {
        System.out.println("Keyword search:" + " " + search);
        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<List<Product>> getAllProducts(@PathVariable int id) {
        System.out.println("Path parameter is:" + " " + id);
        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.OK);
    }

    @PostMapping("/products/add")
    public ResponseEntity<List<Product>> postProduct(@RequestBody Product prod) {
        System.out.println("Newly added product:" + " " + prod);
        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.OK);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product prod) {
        System.out.println("Put this Id:" + " " + id + " " + "with these data:" + " " + prod);
        return new ResponseEntity<>(service.updateAProduct(id), HttpStatus.OK);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        System.out.println("Delete this Id:" + " " + id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }
}
