package com.techpixe.payment.mapper;

import org.mapstruct.Mapper;

import com.techpixe.payment.dto.response.PaymentResponse;
import com.techpixe.payment.entity.Payment;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

	PaymentResponse toResponse(Payment payment);

}