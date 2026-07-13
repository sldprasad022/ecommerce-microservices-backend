package com.techpixe.order.mapper;


import org.mapstruct.Mapper;

import com.techpixe.order.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.order.dto.response.OrderResponse;
import com.techpixe.order.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toResponse(Order order);
    
    OrderPaymentDetailsResponse toPaymentDetails(Order order);

}
