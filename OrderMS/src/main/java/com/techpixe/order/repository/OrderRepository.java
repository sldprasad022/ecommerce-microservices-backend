package com.techpixe.order.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.order.entity.Order;
import com.techpixe.order.enums.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long> {
	
	Optional<Order> findTopByOrderByIdDesc();
	
	Page<Order> findAll(Pageable pageable);

    Page<Order> findByCustomerId(Long customerId, Pageable pageable);
    
    Page<Order> findByOrderStatus(OrderStatus  orderStatus, Pageable pageable);

}
