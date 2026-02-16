package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    @Autowired
    private MessageProducer producer;

    @GetMapping("/publish")
    public String publish(@RequestParam("msg") String message) {
        producer.sendMessage("my-topic", message);
        return "Message sent to Kafka successfully!";
    }
}
