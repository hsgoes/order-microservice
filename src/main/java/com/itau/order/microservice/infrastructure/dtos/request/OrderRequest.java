package com.itau.order.microservice.infrastructure.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Getter
@AllArgsConstructor
@ToString
public class OrderRequest {
    @NotBlank(message = "o id do cliente é obrigatório")
    private String customerId;
    @NotBlank(message = "o id do produto é obrigatório")
    private String productId;
    @NotBlank(message = "a categoria é obrigatória")
    private String category;
    @NotBlank(message = "o canal de vendas é obrigatório")
    private String salesChannel;
    @NotBlank(message = "o método de pagamento é obrigatório")
    private String paymentMethod;
    @Min(value = 1, message = "o valor total do prêmio mensal deve ser positivo")
    private double totalMonthlyPremiumAmount;
    @Min(value = 1, message = "o valor do prêmio mensal deve ser positivo")
    private double insuredAmount;
    private Map<String, Double> coverages;
    private List<String> assistances;
}