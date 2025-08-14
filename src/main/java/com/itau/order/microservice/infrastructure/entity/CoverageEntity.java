package com.itau.order.microservice.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

//@Entity(name = "coverages")
public class CoverageEntity {

    @Id
    private UUID id;
    private String type;
    private String value;
}
