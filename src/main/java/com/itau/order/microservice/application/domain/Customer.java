package com.itau.order.microservice.application.domain;

import com.itau.order.microservice.application.enums.CustomerClassification;

import java.util.List;
import java.util.UUID;

public class Customer {
    private UUID id;
    private CustomerClassification classification;
    private List<Occurrence> occurrences;
}
