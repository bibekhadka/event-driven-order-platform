package com.bibek.order.messaging;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.bibek.order.events.OrderCreatedEvent;

@Component
public class OrderEventPublisher {

	private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

	@Autowired
	public OrderEventPublisher(KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void publish(OrderCreatedEvent event) {
		kafkaTemplate.send("order.created.v1", event.orderId().toString(), event);
	}
}
