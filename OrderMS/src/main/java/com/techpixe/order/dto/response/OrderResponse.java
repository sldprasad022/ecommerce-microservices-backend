package com.techpixe.order.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.order.enums.OrderStatus;
import com.techpixe.order.enums.PaymentStatus;

import lombok.Data;

@Data
public class OrderResponse {

	private Long id;

	private String orderNumber;

	private Long customerId;

	private String productCode;

	private String productName;

	private BigDecimal price;

	private Integer quantity;

	private BigDecimal totalAmount;

	private OrderStatus orderStatus;

	private PaymentStatus paymentStatus;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

}
