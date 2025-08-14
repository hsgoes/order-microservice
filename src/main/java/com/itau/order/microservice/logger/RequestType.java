package com.itau.order.microservice.logger;

public enum RequestType {
    CREATE_ORDER("CREATE_ORDER"),
    CANCEL_ORDER("CANCEL_ORDER"),
    GET_CUSTOMER_ORDERS("GET_CUSTOMER_ORDERS"),
    GET_ORDER("GET_ORDER");

    public final String description;

    RequestType(String description) {
        this.description = description;
    }
}
