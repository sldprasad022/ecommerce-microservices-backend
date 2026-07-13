package com.techpixe.product.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.product.enums.Category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products", indexes = { @Index(name = "idx_product_code", columnList = "product_code"),
		@Index(name = "idx_product_name", columnList = "product_name"),
		@Index(name = "idx_product_category", columnList = "category"),
		@Index(name = "idx_product_brand", columnList = "brand"),
		@Index(name = "idx_product_active", columnList = "active") })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "product_code", nullable = false, unique = true, length = 30)
	private String productCode;

	@Column(name = "product_name", nullable = false, length = 100)
	private String productName;

	@Column(length = 1000)
	private String description;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal price;

	@Column(nullable = false)
	private Integer availableQuantity;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 50)
	private Category category;

	@Column(nullable = false, length = 100)
	private String brand;

	@Column(nullable = false)
	@Builder.Default
	private Boolean active = true;

	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@Column(nullable = false)
	private LocalDateTime updatedAt;

	@PrePersist
	public void prePersist() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	public void preUpdate() {
		updatedAt = LocalDateTime.now();
	}

}
