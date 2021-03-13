package com.app.service;

import java.time.LocalDate;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.IDailyRevenueDao;
import com.app.pojos.DailyRevenue;

@Service
@Transactional
public class DailyRevenueServiceImpl implements IDailyRevenueService {
	
	@Autowired
	private IDailyRevenueDao dailyRevenueRepo;
	
	@Override
	public DailyRevenue getTodaysRevenue() {
		return dailyRevenueRepo.findByDate(LocalDate.now());
	}

}
