package com.itau.order.microservice.application.enums;

public enum CustomerClassification {
    REGULAR("Regular"),
    HIGH_RISK("High Risk"),
    PREFERENTIAL("Preferential"),
    NO_INFO("No Information");

    public final String description;

    CustomerClassification(String description) {
        this.description = description;
    }

    public static CustomerClassification fromString(String description) {
        for (CustomerClassification classification : CustomerClassification.values()) {
            if (classification.name().equalsIgnoreCase(description)) {
                return classification;
            }
        }
        throw new IllegalArgumentException("Unknown classification: " + description);
    }
}
