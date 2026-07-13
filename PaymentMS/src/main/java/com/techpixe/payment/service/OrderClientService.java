package com.techpixe.payment.service;

import com.techpixe.payment.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.payment.dto.response.OrderPaymentDetailsResponse;

public interface OrderClientService {

    OrderPaymentDetailsResponse getOrderPaymentDetails(Long orderId);

    void updatePaymentStatus(Long orderId,UpdatePaymentStatusRequest request);
                             

}