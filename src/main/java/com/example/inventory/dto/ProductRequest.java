package com.example.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "sku must not be blank") String sku,
        @NotBlank(message = "name must not be blank") String name,
        @NotBlank(message = "category must not be blank") String category,
        @NotNull(message = "price is required")
        @Positive(message = "price must be greater than 0") BigDecimal price,
        @Min(value = 0, message = "stock must not be negative") int stock,
        @NotNull(message = "supplierId is required") Long supplierId) {
}
