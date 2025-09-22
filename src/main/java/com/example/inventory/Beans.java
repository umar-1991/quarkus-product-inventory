package com.example.inventory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class Beans {
    @Produces
    @ApplicationScoped
    public ProductRepository productRepository() {
        return new ProductRepository();
    }
}
