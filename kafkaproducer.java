package com.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


//http://localhost:8080/api/send?message=MESSAGE in POSTMAN

@RestController
@RequestMapping("/api")
public class kafkaproducer {
    
//     private final KafkaTemplate<String, String> kafkaTemplate;

//     public kafkaproducer(KafkaTemplate<String, String> kafkaTemplate) {
//         this.kafkaTemplate = kafkaTemplate;
//     }
//   @PostMapping("/send")
//   public String sendmessage(@RequestParam String message) {
//       kafkaTemplate.send("my-topic-new", message); //if you write a new topic here, it will create a new topic in kafka

//       return "Message sent: " + message; //shows in POSTMAN
//   }

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    public kafkaproducer(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
  
   @PostMapping("/sendLocation")
   public String sendLocation(@RequestParam String message) {
    RiderLocation location = 
                            new RiderLocation("rider123", 37.7749, -122.4194);

    kafkaTemplate.send("rider-locations", location);
     
       
       return "Location sent: " + location.getRiderId(); 
   }
   
}
