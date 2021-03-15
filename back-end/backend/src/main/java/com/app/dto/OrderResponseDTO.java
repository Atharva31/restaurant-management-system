package com.app.dto;

import java.util.List;

import com.app.pojos.Orders;

public class OrderResponseDTO {
 
	 private List<Orders> orders;

	public List<Orders> getOrders() {
		return orders;
	}

	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}

	public OrderResponseDTO(List<Orders> orders) {
		this.orders = orders;
	}

	public OrderResponseDTO() {
	}

	@Override
	public String toString() {
		return "OrderResponseDTO [orders=" + orders + "]";
	}
	 
	 
}
