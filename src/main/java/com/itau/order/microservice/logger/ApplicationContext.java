package com.itau.order.microservice.logger;

public class ApplicationContext {

    private static final ThreadLocal<String> correlationIdHolder = new ThreadLocal<>();

    public static void setCorrelationId(String correlationId) {
        correlationIdHolder.set(correlationId);
    }

    public static String getCorrelationId() {
        return correlationIdHolder.get();
    }

    public static void clear() {
        correlationIdHolder.remove();
    }
}
