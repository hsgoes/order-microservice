package com.itau.order.microservice.application.enums;

public enum FraudAnalysis {
    FRAUD("Fraud"),
    SUSPICIOUS("Suspicious");

    private final String description;

    FraudAnalysis(String description) {
        this.description = description;
    }

    public static FraudAnalysis fromString(String description) {
        for (FraudAnalysis analysis : values()) {
            if (analysis.description.equalsIgnoreCase(description)) {
                return analysis;
            }
        }
        throw new IllegalArgumentException("Unknown description: " + description);
    }
}
