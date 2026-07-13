package com.techpixe.order.serviceImpl;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techpixe.order.dto.request.CreateOrderRequest;
import com.techpixe.order.dto.request.ReduceStockRequest;
import com.techpixe.order.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.order.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.order.dto.response.OrderResponse;
import com.techpixe.order.dto.response.ProductResponse;
import com.techpixe.order.entity.Order;
import com.techpixe.order.enums.OrderStatus;
import com.techpixe.order.enums.PaymentStatus;
import com.techpixe.order.exception.ForbiddenException;
import com.techpixe.order.exception.InsufficientStockException;
import com.techpixe.order.exception.OrderAlreadyCancelledException;
import com.techpixe.order.exception.OrderCannotBeCancelledException;
import com.techpixe.order.exception.OrderNotFoundException;
import com.techpixe.order.exception.ProductNotFoundException;
import com.techpixe.order.mapper.OrderMapper;
import com.techpixe.order.repository.OrderRepository;
import com.techpixe.order.security.UserContext;
import com.techpixe.order.service.OrderService;
import com.techpixe.order.service.ProductClientService;
import com.techpixe.order.util.OrderNumberGenerator;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;
	private final OrderMapper orderMapper;
	private final ProductClientService productClientService;
	private final UserContext userContext;

	@Override
	public OrderResponse createOrder(CreateOrderRequest request) {

		log.info("Creating Order for Product : {}", request.getProductCode());

		ProductResponse product = fetchProduct(request.getProductCode());

		validateStock(product, request.getQuantity());

		reduceProductStock(request);

		Order order = buildOrder(request, product, userContext.getUserId());

		// First Save
		order = orderRepository.save(order);

		// Generate Order Number
		order.setOrderNumber(OrderNumberGenerator.generate(order.getId()));

		// Update
		order = orderRepository.save(order);

		log.info("Order Created Successfully : {}", order.getOrderNumber());

		return orderMapper.toResponse(order);
	}

	private ProductResponse fetchProduct(String productCode) {
		ProductResponse product = productClientService.getProductByCode(productCode);
		if (product == null) {
			throw new ProductNotFoundException("Product not found : " + productCode);
		}
		return product;
	}

	private void validateStock(ProductResponse product, Integer quantity) {
		if (product.getAvailableQuantity() < quantity) {
			throw new InsufficientStockException("Insufficient stock available");
		}
	}

	private void reduceProductStock(CreateOrderRequest request) {
		productClientService.reduceStock(new ReduceStockRequest(request.getProductCode(), request.getQuantity()));
	}

	private Order buildOrder(CreateOrderRequest request, ProductResponse product, Long userId) {
		Order order = new Order();

		order.setCustomerId(userId);

		order.setProductCode(product.getProductCode());

		order.setProductName(product.getProductName());

		order.setPrice(product.getPrice());

		order.setQuantity(request.getQuantity());

		order.setTotalAmount(calculateTotal(product.getPrice(), request.getQuantity()));

		order.setOrderStatus(OrderStatus.CONFIRMED);

		order.setPaymentStatus(PaymentStatus.PENDING);

		return order;
	}

	private BigDecimal calculateTotal(BigDecimal price, Integer quantity) {

		return price.multiply(BigDecimal.valueOf(quantity));
	}
	// ---------------------------------------------------------------

	@Override
	@Transactional(readOnly = true)
	public OrderResponse getOrderById(Long orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found with Id : " + orderId));

		// ROLE_USER can access only own order
		if (userContext.isUser() && !order.getCustomerId().equals(userContext.getUserId())) {
			throw new ForbiddenException("You are not authorized to view this order.");
		}
		return orderMapper.toResponse(order);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<OrderResponse> getAllOrders(int page, int size) {
		if (userContext.isUser()) {
			throw new ForbiddenException("You are not authorized to access all orders.");
		}

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
		Page<Order> result = orderRepository.findAll(pageable);
		return result.map(orderMapper::toResponse);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<OrderResponse> getOrdersByCustomerId(int page, int size) {

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
		Page<Order> result = orderRepository.findByCustomerId(userContext.getUserId(), pageable);
		return result.map(orderMapper::toResponse);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<OrderResponse> getOrdersByStatus(OrderStatus orderStatus, int page, int size) {
		if (userContext.isUser()) {
			throw new ForbiddenException("You are not authorized to access this resource.");
		}

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
		Page<Order> result = orderRepository.findByOrderStatus(orderStatus, pageable);
		return result.map(orderMapper::toResponse);
	}

	@Override
	public void cancelOrder(Long orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found with id : " + orderId));

		if (userContext.isUser() && !order.getCustomerId().equals(userContext.getUserId())) {
			throw new ForbiddenException("You are not authorized to cancel this order.");
		}

		if (order.getOrderStatus() == OrderStatus.DELIVERED) {
			throw new OrderCannotBeCancelledException("Delivered order cannot be cancelled.");
		}

		if (order.getOrderStatus() == OrderStatus.CANCELLED) {
			throw new OrderAlreadyCancelledException("Order is already cancelled.");
		}

		order.setOrderStatus(OrderStatus.CANCELLED);

		orderRepository.save(order);
	}

	@Override
	public OrderResponse updatePaymentStatus(Long orderId, UpdatePaymentStatusRequest updatePaymentStatusRequest) {
		if (userContext.isUser()) {
			throw new ForbiddenException("You are not authorized to update payment status.");
		}

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found : " + orderId));
		order.setPaymentStatus(updatePaymentStatusRequest.getPaymentStatus());
		order = orderRepository.save(order);
		return orderMapper.toResponse(order);
	}

	@Override
	@Transactional(readOnly = true)
	public OrderPaymentDetailsResponse getOrderPaymentDetails(Long orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found : " + orderId));

		return orderMapper.toPaymentDetails(order);
	}

	@Override
	public void updatePaymentStatusInternal(Long orderId, UpdatePaymentStatusRequest request) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found"));
		order.setPaymentStatus(request.getPaymentStatus());

		orderRepository.save(order);
	}

}