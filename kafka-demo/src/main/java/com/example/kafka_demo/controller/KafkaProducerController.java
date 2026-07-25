package com.example.kafka_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// First change in feature branch
    @RestController
    public class KafkaProducerController {

        @Autowired
        private KafkaTemplate<String, String> kafkaTemplate;

        @GetMapping("/send")
        public String sendMessage() {

            kafkaTemplate.send("my-topic", "Hello Kafka");

            return "Message Sent Successfully";
        }
    }

