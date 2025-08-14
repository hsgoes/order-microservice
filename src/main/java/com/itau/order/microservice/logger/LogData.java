package com.itau.order.microservice.logger;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@Data
public class LogData {

    private String correlationId;
    private String controller;
    private String method;
    private Object request;
    private Object response;
    private String exception;
    private String message;
    private Instant timestamp;

    public LogData() {
        this.timestamp = Instant.now();
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();

        if (correlationId != null) map.put("correlationId", correlationId);
        if (controller != null) map.put("controller", controller);
        if (method != null) map.put("method", method);
        if (request != null) map.put("request", request);
        if (response != null) map.put("response", response);
        if (exception != null) map.put("exception", exception);
        if (message != null) map.put("message", message);
        if (timestamp != null) map.put("timestamp", timestamp.toString());

        return map;
    }
}
