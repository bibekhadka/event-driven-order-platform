package com.bibek.order.service.impl;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bibek.order.domain.Order;
import com.bibek.order.mapper.OrderMapper;
import com.bibek.order.messaging.OrderEventPublisher;
import com.bibek.order.repository.OrderRepository;
import com.bibek.order.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;
	private final OrderEventPublisher orderEventPublisher;
	private final OrderMapper orderMapper;

	@Autowired
	public OrderServiceImpl(OrderRepository orderRepository, OrderEventPublisher orderEventPublisher,
			OrderMapper orderMapper) {
		this.orderRepository = orderRepository;
		this.orderEventPublisher = orderEventPublisher;
		this.orderMapper = orderMapper;
	}

	@Override
	public Order createOrder(Order order) {
		var externalRequestId = order.getExternalRequestId();
		if (Objects.nonNull(externalRequestId)) {
			orderRepository.findByExternalRequestId(externalRequestId);
		}

		order = orderRepository.save(order);
		orderEventPublisher.publish(orderMapper.toEvent(order));
		return order;

	}

}
