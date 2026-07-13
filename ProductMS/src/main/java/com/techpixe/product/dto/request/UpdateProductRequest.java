package com.techpixe.product.dto.request;


import java.math.BigDecimal;

import com.techpixe.product.enums.Category;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class UpdateProductRequest {

    @Size(max = 100)
    private String productName;

    @Size(max = 1000)
    private String description;

    
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    private BigDecimal price;

    
    @Positive(message = "Available quantity must be greater than zero")
    private Integer availableQuantity;

    
    private Category category;

    
    @Size(max = 100)
    private String brand;

    private Boolean active;

}