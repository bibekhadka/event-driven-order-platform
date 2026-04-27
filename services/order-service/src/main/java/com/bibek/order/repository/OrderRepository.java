package com.bibek.order.repository;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bibek.order.domain.Order;

@Repository
public interface OrderRepository extends CrudRepository<Order, UUID> {
	Order findByExternalRequestId(String findByExternalRequestId);
}
