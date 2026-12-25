package com.ticktrade.ticktradebackend.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateProductRequest(
        @NotBlank @Size(
                min = 2,
                max = 50,
                message = "The Name must be between 2 and 50 characters.")
        String name,

        @Size(
                min = 5,
                max = 500,
                message = "The Product Description must be between 5 and 500 characters.")
        String description,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.1",
                inclusive = true,
                message = "Price must be greater than 0.1")
        BigDecimal price,

        @NotNull(message = "Price is required")
        @Size(
                min = 1,
                max = 10,
                message = "Stock Level must be between 1 and 10")
        Integer stockLevel,

        String imageUrl,

        @NotNull(message = "Published status is required")
        Boolean isPublished
) {
}
