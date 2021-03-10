package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.ICustomerDao;
import com.app.pojos.Customer;

@Service
@Transactional
public class CustomerServiceImpl implements IServiceCustomer {
	
	@Autowired
	private ICustomerDao customerRepo;
	
	
	@Override
	public String registerCustomer(Customer customer) {
		customerRepo.save(customer);
		return null;
	}
	
	public Customer validateCustomer(String email,String password)
	{
		return customerRepo.validateCustomer(email, password).get();
		
	}

}
