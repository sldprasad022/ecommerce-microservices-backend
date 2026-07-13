package com.techpixe.order.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class OrderNumberGenerator {

    private OrderNumberGenerator() {
    }

    public static String generate(Long id) {

        return "ORD-"
                + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)
                + "-"
                + String.format("%06d", id);

    }

}