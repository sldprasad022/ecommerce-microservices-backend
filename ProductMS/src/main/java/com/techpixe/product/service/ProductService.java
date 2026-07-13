package com.techpixe.product.service;

import org.springframework.data.domain.Page;

import com.techpixe.product.dto.request.CreateProductRequestDto;
import com.techpixe.product.dto.request.ReduceStockRequestDto;
import com.techpixe.product.dto.request.UpdateProductRequest;
import com.techpixe.product.dto.response.ProductResponse;
import com.techpixe.product.enums.Category;

public interface ProductService {
	void createProduct(CreateProductRequestDto createProductRequestDto);

	ProductResponse getProduct(Long id);

	Page<ProductResponse> getAll(int page, int size);

	ProductResponse updateProduct(Long id, UpdateProductRequest request);

	void deleteProduct(Long id);

	Page<ProductResponse> searchProducts(String keyword, int page, int size);

	Page<ProductResponse> getProductsByCategory(Category category, int page, int size);

	ProductResponse getProductByCode(String productCode);

	void reduceStock(ReduceStockRequestDto reduceStockRequestDto);

}
