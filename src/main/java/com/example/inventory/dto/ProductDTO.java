package com.example.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductDTO(
    @NotBlank String id,
    @NotBlank String name,
    @NotNull @Positive Double price,
    @NotNull @Positive Integer stock,
    @NotBlank String category
) {}