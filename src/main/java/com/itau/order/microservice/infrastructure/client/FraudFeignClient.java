package com.itau.order.microservice.infrastructure.client;

import com.itau.order.microservice.application.domain.Fraud;

import com.itau.order.microservice.infrastructure.dtos.request.FraudRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "FraudClient", url = "${fraud.service.url}")
public interface FraudFeignClient {
    @PostMapping(consumes = "application/json", produces = "application/json")
    Fraud analyze(@RequestBody FraudRequest fraudRequest);
}
