package com.techpixe.order.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.order.dto.request.CreateOrderRequest;
import com.techpixe.order.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.order.dto.response.OrderResponse;
import com.techpixe.order.enums.OrderStatus;
import com.techpixe.order.service.OrderService;
import com.techpixe.order.util.APIResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    
    @PostMapping("/create")
    public ResponseEntity<String> createOrder(@RequestBody String body) {

        System.out.println("BODY = " + body);

        return ResponseEntity.ok("SUCCESS");
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<APIResponse<OrderResponse>> getOrder( @PathVariable Long orderId) 
    {

        OrderResponse result = orderService.getOrderById(orderId);
        return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(),"Order fetched successfully",result));                   
    }
    
    @GetMapping
    public ResponseEntity<APIResponse<Page<OrderResponse>>> getAllOrders(
    											@RequestParam(defaultValue = "0") int page,
    											@RequestParam(defaultValue = "10") int size)
    {	 	
        Page<OrderResponse> result = orderService.getAllOrders(page, size);
        return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(),"Orders fetched successfully",result));
    }
    
    @GetMapping("/my-orders")
    public ResponseEntity<APIResponse<Page<OrderResponse>>> getOrdersByCustomerId(
											            @RequestParam(defaultValue = "0") int page,
											            @RequestParam(defaultValue = "10") int size) {
        Page<OrderResponse> result = orderService.getOrdersByCustomerId(page, size);
        return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(),"Orders fetched successfully",result));
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<APIResponse<Page<OrderResponse>>> getOrdersByStatus(
													            @PathVariable OrderStatus status,
													            @RequestParam(defaultValue = "0") int page,
													            @RequestParam(defaultValue = "10") int size)
    {
        Page<OrderResponse> result = orderService.getOrdersByStatus(status,page, size);
        return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(),"Orders fetched successfully",result));
    }
    
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<APIResponse<Void>> cancelOrder(@PathVariable Long orderId)
    {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(),"Order cancelled successfully",null));                   
    }
    
    @PatchMapping("/{orderId}/payment-status")
    public ResponseEntity<APIResponse<OrderResponse>> updatePaymentStatus(@PathVariable Long orderId,@Valid @RequestBody UpdatePaymentStatusRequest updatePaymentStatusRequest)        
    {
        OrderResponse result = orderService.updatePaymentStatus(orderId, updatePaymentStatusRequest);
        return ResponseEntity.ok(APIResponse.success( HttpStatus.OK.value(),"Payment status updated successfully", result));                  
    }
    
   
    
}