package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.custom_excs.CustomerHandlingException;
import com.app.dao.ICustomerDao;
import com.app.pojos.Customer;

@Service
@Transactional
public class CustomerServiceImpl implements IServiceCustomer{
	
	@Autowired
	private ICustomerDao customerRepo;
	
	
	@Override
	public Customer registerCustomer(Customer customer) {
		try {
		customerRepo.save(customer);
		return customer;
		}catch(RuntimeException ex) {
			throw new CustomerHandlingException("Failed to Register Customer");
		}
	}
	
	@Override
	public Customer validateCustomer(String email,String password)
	{
		   
		return customerRepo.validateCustomer(email, password).get();
		
	}

}
