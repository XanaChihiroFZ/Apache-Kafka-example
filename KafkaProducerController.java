package com.kafka.consumer.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//http://localhost:8081/produce?message=message 
@RestController
@RequestMapping("/produce")
public class KafkaProducerController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "mytopic";

    @PostMapping
    public String sendMessage(@RequestParam String message) {
        kafkaTemplate.send(TOPIC, message);
        return "Message sent to this consumer from either cmd or POSTMAN: " + message; //shows up in POSTMAN
    }
}