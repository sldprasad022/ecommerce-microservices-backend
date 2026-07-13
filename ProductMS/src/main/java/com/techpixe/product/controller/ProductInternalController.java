package com.techpixe.product.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.product.dto.request.ReduceStockRequestDto;
import com.techpixe.product.dto.response.ProductResponse;
import com.techpixe.product.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/v1/products")
@RequiredArgsConstructor
public class ProductInternalController {

	private final ProductService productService;

	@GetMapping("/{productCode}")
	public ResponseEntity<ProductResponse> getProduct(@PathVariable String productCode) {
		ProductResponse result = productService.getProductByCode(productCode);
		return ResponseEntity.ok(result);
	}

	@PutMapping("/reduce-stock")
	public ResponseEntity<Void> reduceStock(@RequestBody ReduceStockRequestDto reduceStockRequestDto) {
		productService.reduceStock(reduceStockRequestDto);
		return ResponseEntity.ok().build();
	}
}
