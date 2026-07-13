package com.techpixe.product.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.product.dto.request.CreateProductRequestDto;
import com.techpixe.product.dto.request.ReduceStockRequestDto;
import com.techpixe.product.dto.request.UpdateProductRequest;
import com.techpixe.product.dto.response.ProductResponse;
import com.techpixe.product.enums.Category;
import com.techpixe.product.service.ProductService;
import com.techpixe.utils.APIResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
	
	private final ProductService productService;
	
	@PostMapping
	public ResponseEntity<APIResponse<Void>> createProduct(@Valid @RequestBody CreateProductRequestDto createProductRequestDto)
	{
		productService.createProduct(createProductRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(APIResponse.success(HttpStatus.CREATED.value(), "Product Created Successfully", null));
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<APIResponse<ProductResponse>> getProduct(@PathVariable Long productId)
	{
		ProductResponse result = productService.getProduct(productId);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product data retrieved successfully", result));
	}
	
	@GetMapping
	public ResponseEntity<APIResponse<Page<ProductResponse>>> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<ProductResponse> result = productService.getAll(page, size);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product data retrieved successfully", result));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<APIResponse<ProductResponse>> updateProduct(@PathVariable Long id, @Valid @RequestBody UpdateProductRequest updateProductRequest)
	{
		ProductResponse result = productService.updateProduct(id, updateProductRequest);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product Updated Successfully", result));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse<Void>> deleteProduct(@PathVariable Long id)
	{
		productService.deleteProduct(id);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product Deleted Successfully", null));
	}
	
	@GetMapping("/search")
	public ResponseEntity<APIResponse<Page<ProductResponse>>> searchProducts(@RequestParam String keyword, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<ProductResponse> result = productService.searchProducts(keyword, page, size);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product data retrieved successfully", result));	
	}
	
	@GetMapping("/categeory/{categeory}")
	public ResponseEntity<APIResponse<Page<ProductResponse>>> getProductsByCategeory(@PathVariable Category categeory, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<ProductResponse> result = productService.getProductsByCategory(categeory, page, size);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product data retrieved successfully", result));	
	}
	
	@GetMapping("/code/{productCode}")
	public ResponseEntity<APIResponse<ProductResponse>> getProductByCode(@PathVariable String productCode)
	{
		ProductResponse result = productService.getProductByCode(productCode);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product data retrieved successfully", result));
	}
	
	@PutMapping("/reduce-stock")
	public ResponseEntity<APIResponse<Void>> reduceStock(@Valid @RequestBody ReduceStockRequestDto reduceStockRequestDto)
	{
		productService.reduceStock(reduceStockRequestDto);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.CREATED.value(), "Product stock updated successfully", null));
	}

}
