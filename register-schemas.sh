#!/bin/bash

echo "Registrando schema SubscriptionEvent..."
curl -X POST -H "Content-Type: application/vnd.schemaregistry.v1+json" \
  --data '{"schema":"{\"namespace\":\"com.itau.order.microservice.infrastructure.event\",\"type\":\"record\",\"name\":\"SubscriptionEvent\",\"fields\":[{\"name\":\"orderId\",\"type\":\"string\"},{\"name\":\"productId\",\"type\":\"string\"},{\"name\":\"customerId\",\"type\":\"string\"},{\"name\":\"subscriptionState\",\"type\":{\"type\":\"enum\",\"name\":\"SubscriptionState\",\"symbols\":[\"ACCEPTED\",\"DENIED\"]}}]}"}' \
  http://localhost:8082/subjects/insurance-subscription-topic-value/versions


echo -e "\nRegistrando schema PaymentEvent..."
curl -X POST -H "Content-Type: application/vnd.schemaregistry.v1+json" \
  --data '{ "schema": "{\"namespace\":\"com.itau.order.microservice.infrastructure.event\",\"type\":\"record\",\"name\":\"PaymentEvent\",\"fields\":[{\"name\":\"orderId\",\"type\":\"string\"},{\"name\":\"productId\",\"type\":\"string\"},{\"name\":\"customerId\",\"type\":\"string\"},{\"name\":\"paymentState\",\"type\":{\"type\":\"enum\",\"name\":\"PaymentState\",\"symbols\":[\"ACCEPTED\",\"DENIED\"]}}]}" }' \
  http://localhost:8082/subjects/payment-topic-value/versions

echo -e "\nSchemas registrados."
