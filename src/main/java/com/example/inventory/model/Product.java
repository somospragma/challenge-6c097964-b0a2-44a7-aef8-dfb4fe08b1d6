package com.example.inventory.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
public class Product {
    @Id
    private String id;
    @NotBlank
    private String name;
    @NotNull
    @Positive
    private Double price;
    @NotNull
    @Positive
    private Integer stock;
    @NotBlank
    private String category;

    // Constructors, getters, and setters
}