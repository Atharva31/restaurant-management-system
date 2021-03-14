package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.IAdminDao;
import com.app.dao.IRestaurantTableDao;
import com.app.pojos.RestaurantTable;

@Service
@Transactional
public class WaiterServiceImpl implements IWaiterService {
	
	@Autowired
	private IRestaurantTableDao restaurantTableRepo;
	@Autowired
	private IAdminDao adminRepo;

	@Override
	public String assignWaiter(int waiterId, int tableNo) {
		RestaurantTable table = restaurantTableRepo.findBytableNo(tableNo);
		table.setWaiter(adminRepo.getOne(waiterId));
		return "Assigned Waiter Successfully";
	}

}
