package com.techpixe.order.service;

import com.techpixe.order.dto.request.ReduceStockRequest;
import com.techpixe.order.dto.response.ProductResponse;

public interface ProductClientService {
	
	ProductResponse getProductByCode(String productCode);
	
	void reduceStock(ReduceStockRequest request);

}
