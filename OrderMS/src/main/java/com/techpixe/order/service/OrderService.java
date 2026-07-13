package com.techpixe.order.service;

import org.springframework.data.domain.Page;

import com.techpixe.order.dto.request.CreateOrderRequest;
import com.techpixe.order.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.order.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.order.dto.response.OrderResponse;
import com.techpixe.order.enums.OrderStatus;

public interface OrderService {
	
	OrderResponse createOrder(CreateOrderRequest createOrderRequest);

    OrderResponse getOrderById(Long orderId);

    Page<OrderResponse> getAllOrders(int page, int size);

    Page<OrderResponse> getOrdersByCustomerId(int page, int size);

    Page<OrderResponse> getOrdersByStatus(OrderStatus orderStatus, int page, int size);

    void cancelOrder(Long orderId);

    OrderResponse updatePaymentStatus(Long orderId,UpdatePaymentStatusRequest updatePaymentStatusRequest);
    
    OrderPaymentDetailsResponse getOrderPaymentDetails(Long orderId);
    
    void updatePaymentStatusInternal(Long orderId,UpdatePaymentStatusRequest request);
  
}
