package com.app.service;

import com.app.pojos.OrderCategory;

public interface IOrderService {
	String addOrder(int tableNo,int chefId,int customerId, OrderCategory category);
	public String cancelOrder(int id);
	
	public String preparedOrder(int id);

}