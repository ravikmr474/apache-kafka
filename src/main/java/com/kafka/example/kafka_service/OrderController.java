package com.kafka.example.kafka_service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderProducer producer;

    @PostMapping
    public String createOrder(
            @RequestBody Order order) {

        producer.sendOrder(order);

        return "Order Sent To Kafka";
    }
}