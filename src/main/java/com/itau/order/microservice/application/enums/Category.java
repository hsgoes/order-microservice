package com.itau.order.microservice.application.enums;

public enum Category {
    LIFE("Life"),
    RESIDENTIAL("Residential"),
    AUTO("Auto"),
    BUSINESS("Business"),
    OTHER("Other");

    public final String description;

    Category(String description) {
        this.description = description;
    }

    public static Category fromString(String description) {
        for (Category category : Category.values()) {
            if (category.name().equalsIgnoreCase(description)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown category: " + description);
    }
}
