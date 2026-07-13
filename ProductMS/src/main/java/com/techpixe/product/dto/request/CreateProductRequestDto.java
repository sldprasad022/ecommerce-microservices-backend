package com.techpixe.product.dto.request;

import java.math.BigDecimal;

import com.techpixe.product.enums.Category;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateProductRequestDto {

    @NotBlank(message = "Product code is required")
    @Size(max = 30)
    private String productCode;

    @NotBlank(message = "Product name is required")
    @Size(max = 100)
    private String productName;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Available quantity is required")
    @Positive(message = "Available quantity must be greater than zero")
    private Integer availableQuantity;

    @NotNull(message = "Category is required")
    private Category category;

    @NotBlank(message = "Brand is required")
    @Size(max = 100)
    private String brand;

}