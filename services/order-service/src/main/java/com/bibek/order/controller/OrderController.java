package com.bibek.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bibek.order.dto.OrderDTO;
import com.bibek.order.mapper.OrderMapper;
import com.bibek.order.service.OrderService;

@RestController
public class OrderController {

	private final OrderService orderService;
	private final OrderMapper orderMapper;

	@Autowired
	public OrderController(OrderService orderService, OrderMapper orderMapper) {
		this.orderService = orderService;
		this.orderMapper = orderMapper;
	}

	@PostMapping("/api/v1/orders")
	public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO order) {
		return ResponseEntity.ok(orderMapper.toDTO(orderService.createOrder(orderMapper.toEntity(order))));
	}

}
