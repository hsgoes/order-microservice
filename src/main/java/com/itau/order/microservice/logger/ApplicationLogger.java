package com.itau.order.microservice.logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;

public class ApplicationLogger {

    private final Logger logger;

    public ApplicationLogger(Class<?> clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    public void info(String message, Map<String, Object> fields) {
        logger.info(serialize(message, fields));
    }

    public void warn(String message, Map<String, Object> fields) {
        logger.warn(serialize(message, fields));
    }

    public void error(String message, Map<String, Object> fields) {
        logger.error(serialize(message, fields));
    }

    private String serialize(String message, Map<String, Object> fields) {
        StringBuilder sb = new StringBuilder();
        sb.append(message);

        if (fields != null) {
            fields.forEach((k, v) -> sb.append(",\"").append(k).append("\":\"").append(v).append("\""));
        }

        sb.append("}");
        return sb.toString();
    }
}
