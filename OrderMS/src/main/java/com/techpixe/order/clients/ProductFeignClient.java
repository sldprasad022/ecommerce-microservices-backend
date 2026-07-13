package com.techpixe.order.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.techpixe.order.dto.request.ReduceStockRequest;
import com.techpixe.order.dto.response.ProductResponse;

@FeignClient(name = "product-ms")
public interface ProductFeignClient {

	@GetMapping("/internal/v1/products/{productCode}")
	ResponseEntity<ProductResponse> getProduct(@PathVariable String productCode);

	@PutMapping("/internal/v1/products/reduce-stock")
	ResponseEntity<Void> reduceStock(@RequestBody ReduceStockRequest reduceStockRequest);

}