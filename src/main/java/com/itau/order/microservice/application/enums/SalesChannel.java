package com.itau.order.microservice.application.enums;

public enum SalesChannel {
    MOBILE("Mobile"),
    TELEPHONE("Telephone"),
    OTHER("Other");

    private final String description;


    SalesChannel(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static SalesChannel fromString(String description) {
        for (SalesChannel channel : SalesChannel.values()) {
            if (channel.name().equalsIgnoreCase(description)) {
                return channel;
            }
        }
        throw new IllegalArgumentException("Unknown channel: " + description);
    }
}
