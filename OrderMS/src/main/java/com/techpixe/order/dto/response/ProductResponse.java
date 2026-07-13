package com.techpixe.order.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductResponse {

	private Long id;

	private String productCode;

	private String productName;

	private String description;

	private BigDecimal price;

	private Integer availableQuantity;

	private String category;

	private String brand;

	private Boolean active;

}
