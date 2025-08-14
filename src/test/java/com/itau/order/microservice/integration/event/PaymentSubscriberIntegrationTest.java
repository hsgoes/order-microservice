package com.itau.order.microservice.integration.event;

import com.itau.order.microservice.infrastructure.event.PaymentEvent;
import com.itau.order.microservice.infrastructure.event.PaymentState;
import com.itau.order.microservice.infrastructure.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.testcontainers.containers.DockerComposeContainer;

import java.io.File;
import java.util.UUID;

@SpringBootTest
@Profile("test")
//@Testcontainers
public class PaymentSubscriberIntegrationTest {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

//    @Container
    static DockerComposeContainer composeContainer =
            new DockerComposeContainer(new File("src/test/resources/docker-compose.yaml"))
                    .withExposedService("kafka", 9092)
                    .withExposedService("zookeeper", 2181);

//    @Test
    void testReceivePaymentEvent() {
        PaymentEvent event = new PaymentEvent();

        event.setOrderId(UUID.randomUUID().toString());
        event.setPaymentState(PaymentState.ACCEPTED);

        kafkaTemplate.send("payment-topic", event);
    }
}
