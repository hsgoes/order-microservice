package com.itau.order.microservice.application.enums;

public enum PaymentMethod {
    CREDIT_CARD("Credit Card"),
    DEBIT_CARD("Debit Card"),
    PIX("Pix"),
    DDA("Direct Debit");

    public final String description;

    PaymentMethod(String description) {
        this.description = description;
    }

    public static PaymentMethod fromString(String description) {
        for (PaymentMethod paymentMethod : PaymentMethod.values()) {
            if (paymentMethod.name().equalsIgnoreCase(description)) {
                return paymentMethod;
            }
        }
        throw new IllegalArgumentException("Unknown payment method: " + description);
    }
}
