package com.kafka.example.kafka_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;

	public void sendOrder(Order order) {
		kafkaTemplate.send("orders", order.getId().toString(), order);
		System.out.println("Order Sent: " + order.getId());
	}
}