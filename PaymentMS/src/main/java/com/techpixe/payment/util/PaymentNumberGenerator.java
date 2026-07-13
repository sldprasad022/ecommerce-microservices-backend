package com.techpixe.payment.util;


public class PaymentNumberGenerator {

    private PaymentNumberGenerator() {
    }

    public static String generate(Long id) {
        return String.format("PAY%06d", id);
    }

}
