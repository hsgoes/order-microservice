package com.itau.order.microservice.logger;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Instant;
import java.util.Arrays;
import java.util.UUID;

import static org.springframework.web.context.request.RequestContextHolder.getRequestAttributes;

@Aspect
@Component
public class RestLoggingAspect {

    private final static String X_CORRELATION_ID = "X-Correlation-Id";

    private final ApplicationLogger log = new ApplicationLogger(RestLoggingAspect.class);

    @Before("within(@org.springframework.web.bind.annotation.RestController *)")
    public void logBefore(JoinPoint joinPoint) {
        HttpServletRequest request = getCurrentHttpRequest();

        InitContext(request);

        LogData logData = new LogData();

        logData.setCorrelationId(ApplicationContext.getCorrelationId());
        logData.setController(joinPoint.getTarget().getClass().getSimpleName());
        logData.setMethod(joinPoint.getSignature().getName());
        logData.setRequest(Arrays.toString(joinPoint.getArgs()));

        log.info("Iniciando requisição no controller", logData.toMap());
    }

    @AfterReturning(pointcut = "within(@org.springframework.web.bind.annotation.RestController *)", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {

        LogData logData = new LogData();

        logData.setCorrelationId(ApplicationContext.getCorrelationId());
        logData.setController(joinPoint.getTarget().getClass().getSimpleName());
        logData.setMethod(joinPoint.getSignature().getName());
        logData.setResponse(result != null ? result.toString() : "null");

        log.info("Requisição finalizada no controller", logData.toMap());
    }

    @AfterThrowing(pointcut = "within(@org.springframework.web.bind.annotation.RestController *)", throwing = "ex")
    public void logControllerError(JoinPoint joinPoint, Throwable ex) {
        LogData logData = new LogData();

        logData.setCorrelationId(ApplicationContext.getCorrelationId());
        logData.setTimestamp(Instant.now());
        logData.setController(joinPoint.getTarget().getClass().getSimpleName());
        logData.setMethod(joinPoint.getSignature().getName());
        logData.setException(ex.getClass().getSimpleName());
        logData.setMessage(ex.getMessage());
        logData.setRequest(joinPoint.getArgs());

        log.error("Requisição finalizada com erro no controller", logData.toMap());
    }

    private static void InitContext(HttpServletRequest request) {
        String correlationId = request != null
                ? request.getHeader(X_CORRELATION_ID)
                : null;
        if (correlationId == null) {
            correlationId = UUID.randomUUID().toString();
        }

        ApplicationContext.setCorrelationId(correlationId);
    }

    private HttpServletRequest getCurrentHttpRequest() {
        RequestAttributes requestAttributes = getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes servletRequestAttributes) {
            return servletRequestAttributes.getRequest();
        }
        return null;
    }
}

