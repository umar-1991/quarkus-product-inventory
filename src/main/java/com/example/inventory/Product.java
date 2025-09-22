package com.example.inventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class Product {

    private Long id;

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    @Min(0)
    private Double price;

    private String currency;

    public Product() {
    }

    public Product(Long id, String name, String description, Integer stock, Double price, String currency) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.price = price;
        this.currency = currency;
    }

    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}

    public String getName() { 
    	return name; 
    	}
    public void setName(String name) {
    	this.name = name; 
    	}

    public String getDescription() { 
    	return description; 
    	}
    public void setDescription(String description) { 
    	this.description = description;
    	}

    public Integer getStock() {
    	return stock; 
    	}
    public void setStock(Integer stock) {
    	this.stock = stock; 
    	}

    public Double getPrice() { 
    	return price; 
    	}
    public void setPrice(Double price) {
    	this.price = price; 
    	}

    public String getCurrency() { 
    	return currency; 
    	}
    public void setCurrency(String currency) { 
    	this.currency = currency; 
    	}
}
