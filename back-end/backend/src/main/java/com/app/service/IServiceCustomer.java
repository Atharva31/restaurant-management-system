package com.app.service;

import com.app.pojos.Customer;


public interface IServiceCustomer  {
	public Customer registerCustomer(Customer customer);
	public Customer validateCustomer(String email,String password);
}
