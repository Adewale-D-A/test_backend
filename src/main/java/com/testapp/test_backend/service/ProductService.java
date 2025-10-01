package com.testapp.test_backend.service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.testapp.test_backend.model.Product;

@Service
public class ProductService {
    LocalDateTime today = LocalDateTime.now();

    List<Product> products = Arrays
            .asList(
                    new Product(100, "Rice", "Rich in carbohydrates", "Family", 1000, "Foods", today),
                    new Product(102, "Beans", "Rich in protein", "Drum", 2000, "Foods", today));

    Product singleProduct = new Product(100, "Rice", "Rich in carbohydrates", "Family", 1000, "Foods", today);

    public List<Product> getAllProduct() {
        System.out.println("Got all products " + today);
        return products;
    }

    public Product updateAProduct(int id) {
        System.out.println("Product with ID" + id + "successfully updated");
        return singleProduct;
    }
}
