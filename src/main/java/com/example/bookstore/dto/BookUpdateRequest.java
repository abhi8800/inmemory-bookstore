package com.example.bookstore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record BookUpdateRequest(
    @NotBlank String title,
    @NotBlank String author,
    @NotBlank String isbn,
    @NotNull @DecimalMin(value = "0.0", inclusive = true) BigDecimal price,
    @Min(0) int availableCopies
) {}

