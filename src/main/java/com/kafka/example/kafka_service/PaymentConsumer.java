package com.kafka.example.kafka_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class PaymentConsumer {

//	@KafkaListener(topics = "orders", groupId = "group-new-1")
//	public void consume(String message) {
//
//		System.out.println("MESSAGE RECEIVED !!!= " + message);
//	}

	@KafkaListener(topics = "orders")
	public void consume(Order order) throws Exception {

		System.out.println("Received " + new ObjectMapper().writeValueAsString(order));

	}
}