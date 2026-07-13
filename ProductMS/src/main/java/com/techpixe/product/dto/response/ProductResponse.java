package com.techpixe.product.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.product.enums.Category;

import lombok.Data;

@Data
public class ProductResponse {

	private Long id;

	private String productCode;

	private String productName;

	private String description;

	private BigDecimal price;

	private Integer availableQuantity;

	private Category category;

	private String brand;

	private Boolean active;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

}