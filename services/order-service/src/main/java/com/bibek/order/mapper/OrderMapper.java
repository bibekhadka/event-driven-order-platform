package com.bibek.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.bibek.order.domain.Order;
import com.bibek.order.dto.OrderDTO;
import com.bibek.order.events.OrderCreatedEvent;

@Mapper(componentModel = "spring")
public interface OrderMapper {

	@Mapping(target = "orderId", source = "order.id")
	OrderDTO toDTO(Order order);

	@Mapping(target = "id", source = "order.orderId")
	Order toEntity(OrderDTO order);

	@Mapping(target = "orderId", source = "order.id")
	OrderCreatedEvent toEvent(Order order);

}
