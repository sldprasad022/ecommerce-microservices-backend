package com.techpixe.product.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.product.entity.Product;
import com.techpixe.product.enums.Category;

public interface ProductRepository extends JpaRepository<Product, Long> {
	boolean existsByProductCode(String productCode);

	Optional<Product> findByProductCode(String productCode);

	Page<Product> findByActiveTrue(Pageable pageable);
	
	Page<Product> findByCategory(Category category, Pageable pageable);

	Page<Product> findByCategoryAndActiveTrue(Category category, Pageable pageable);

	Page<Product> findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseAndActiveTrue(String productName,
			String brand, Pageable pageable);
}
