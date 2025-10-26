package com.example.payment.infrastructure.messaging;

import org.springframework.stereotype.Component;

@Component
public class KafkaEventProducer {
    public void send(String topic, String message) {
        System.out.println("Mock Kafka -> " + topic + ": " + message);
    }
}
