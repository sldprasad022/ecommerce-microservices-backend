package com.techpixe.order.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.order.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.order.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.order.service.OrderService;

import lombok.RequiredArgsConstructor;

/**
 * Internal APIs used only for service-to-service communication.
 */

@RestController
@RequestMapping("/internal/v1/orders")
@RequiredArgsConstructor
public class OrderInternalController {

    private final OrderService orderService;

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderPaymentDetailsResponse> getOrderPaymentDetails(@PathVariable Long orderId) {
        return ResponseEntity.ok( orderService.getOrderPaymentDetails(orderId));          
    }

    @PatchMapping("/{orderId}/payment-status")
    public ResponseEntity<Void> updatePaymentStatus(@PathVariable Long orderId,@RequestBody UpdatePaymentStatusRequest request) {
        orderService.updatePaymentStatusInternal(orderId, request);
        return ResponseEntity.ok().build();
    }
}