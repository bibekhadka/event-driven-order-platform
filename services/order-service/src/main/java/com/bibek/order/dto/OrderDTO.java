package com.bibek.order.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.bibek.order.domain.OrderStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class OrderDTO {

	private UUID orderId;
	private String customerId;
	private BigDecimal amount;
	private String externalRequestId; // idempotency key
	@Enumerated(EnumType.STRING)
	private OrderStatus status;

	public UUID getOrderId() {
		return orderId;
	}

	public void setOrderId(UUID orderId) {
		this.orderId = orderId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getExternalRequestId() {
		return externalRequestId;
	}

	public void setExternalRequestId(String externalRequestId) {
		this.externalRequestId = externalRequestId;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

}
