package com.testapp.test_backend.model;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
@Component
public class Product {
    private int id;
    private String name;
    private String description;
    private String brand;
    private int price;
    private String category;
    @JsonIgnore
    private LocalDateTime releaseDate;

    public Product() {

    }

    public Product(int id, String name, String description, String brand, int price, String category,
            LocalDateTime releaseDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.brand = brand;
        this.price = price;
        this.category = category;
        this.releaseDate = releaseDate;
    }

}
