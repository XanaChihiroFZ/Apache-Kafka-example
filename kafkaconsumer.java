package com.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class kafkaconsumer {
    
    @KafkaListener(topics = "mytopic", groupId = "my-new-group")
    public void listen(String message){
        System.out.println("Message received from Kafka topic: " + message);
    }   
    //multiple consumers
     @KafkaListener(topics = "mytopic", groupId = "my-new-group-1")
    public void listen1(String message){
        System.out.println("Message received from Kafka topic: " + message);
    }   

    @KafkaListener(topics = "rider-locations", groupId = "ridier-group")
    public void listenRiderLocation(RiderLocation location){
        System.out.println("Location spotted: " + location.toString() );
    } 
}

