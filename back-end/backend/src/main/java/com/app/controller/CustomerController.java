package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.pojos.Customer;
import com.app.service.IServiceCustomer;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	private IServiceCustomer customerService;
	
	@PostMapping("/register")
	public String registerCustomer(@RequestBody Customer customer) {
		System.out.println("Customer is " + customer);
		customerService.registerCustomer(customer);
		return "Registered Customer Successfully";
	}
}
