package com.example.kafka_demo.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "group1")
    public void consume(String message) {

        System.out.println("Received : " + message);

    }
}
