package com.kafka.producer;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {
    //better to make new topic here rather than in producer class
    //if you want to create a new topic, change the name in the method below
    
    @Bean
    public NewTopic myTopic() {
        return new NewTopic("rider-locations", 1, (short) 1); //topic name, number of partitions, replication factor
    }
}
