package com.itau.order.microservice.application.enums;

public enum OrderState {
    RECEIVED("Received"),
    VALIDATED("Validated"),
    REJECTED("Rejected"),
    PENDING("Pending"),
    APPROVED("Approved"),
    CANCELED("Canceled");

    public final String description;

    OrderState(String state) {
        this.description = state;
    }

    public static OrderState fromString(String description) {
        for (OrderState orderState : OrderState.values()) {
            if (orderState.name().equalsIgnoreCase(description)) {
                return orderState;
            }
        }
        throw new IllegalArgumentException("Unknown order type: " + description);
    }
}
