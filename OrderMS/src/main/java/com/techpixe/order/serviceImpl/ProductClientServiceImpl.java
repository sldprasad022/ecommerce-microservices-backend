package com.techpixe.order.serviceImpl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.techpixe.order.clients.ProductFeignClient;
import com.techpixe.order.dto.request.ReduceStockRequest;
import com.techpixe.order.dto.response.ProductResponse;
import com.techpixe.order.exception.ProductServiceUnavailableException;
import com.techpixe.order.service.ProductClientService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductClientServiceImpl implements ProductClientService {

	private final ProductFeignClient productFeignClient;

	@Override
	@Retry(name = "product-service")
	@CircuitBreaker(name = "product-service", fallbackMethod = "getProductFallback")
	public ProductResponse getProductByCode(String productCode) {
		ProductResponse productResponse = productFeignClient.getProduct(productCode).getBody();
		if (productResponse == null) {
			throw new ProductServiceUnavailableException("Empty response received from Product Service.");
		}
		return productResponse;
	}

	@Override
	@Retry(name = "product-service")
	@CircuitBreaker(name = "product-service", fallbackMethod = "reduceStockFallback")
	public void reduceStock(ReduceStockRequest request) {
		productFeignClient.reduceStock(request);

	}

	// ------------------------------------------------------------------------------
	public ProductResponse getProductFallback(String productCode, Exception ex) {
		throw new ProductServiceUnavailableException(
				"Unable to fetch product : " + productCode + ". Product Service is currently unavailable.");
	}

	public void reduceStockFallback(ReduceStockRequest request, Exception ex) {
		throw new ProductServiceUnavailableException("Unable to reduce stock because Product Service is unavailable.");
	}

}