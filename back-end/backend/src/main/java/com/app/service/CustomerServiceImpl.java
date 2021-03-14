package com.app.service;

import java.util.ArrayList;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.custom_excs.CustomerHandlingException;
import com.app.dao.ICustomerDao;
import com.app.dao.IFeedBackDao;
import com.app.dao.IOrderDao;
import com.app.dao.IRestaurantTableDao;
import com.app.pojos.BookingStatus;
import com.app.pojos.Customer;
import com.app.pojos.OrderStatus;
import com.app.pojos.Feedback;

import ch.qos.logback.classic.db.names.TableName;

@Service
@Transactional

public class CustomerServiceImpl implements IServiceCustomer,UserDetailsService {

	@Autowired
	private ICustomerDao customerRepo;
	
	@Autowired
	private IOrderDao orderRepo;
	@Autowired
	private IRestaurantTableDao restaurantTableRepo;
	
	@Autowired
	private IFeedBackDao feedBackRepo;

	@Override
	public Customer registerCustomer(Customer customer) {
		try {
			customerRepo.save(customer);
			return customer;
		} catch (RuntimeException ex) {
			throw new CustomerHandlingException("Failed to Register Customer");
		}
	}

	@Override
	public Customer validateCustomer(String email, String password) {

		return customerRepo.validateCustomer(email, password).get();

	}
 
	
	 public String addFeedBack(Feedback feedback)
	 {
		 
		 try {
			feedBackRepo.save(feedback);
			 return "feedback saved ";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "falied to five feedback";
		}
	 }
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Customer user = customerRepo.findByUsername(username);
		if (user == null) {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
				new ArrayList<>());
	}
	@Override
	public String payBill(int custId) {
		orderRepo.changeOrderStatus(customerRepo.getOne(custId), OrderStatus.PAID);
		restaurantTableRepo.changeTableStatus(customerRepo.getOne(custId), BookingStatus.FREE);
		return "Successfully Paid the bill";
	}

}
