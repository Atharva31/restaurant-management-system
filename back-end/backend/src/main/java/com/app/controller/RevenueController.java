package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.pojos.MonthlyRevenue;
import com.app.service.IDailyRevenueService;
import com.app.service.IMonthlyRevenueService;

@RestController
@RequestMapping("/revenue")
public class RevenueController {
	
	@Autowired
	private IDailyRevenueService dailyRevenueService;
	@Autowired
	private IMonthlyRevenueService monthlyRevenueService;
	
	@GetMapping("/daily")
	public ResponseEntity<?> getTodaysRevenue(){
		return new ResponseEntity<>(dailyRevenueService.getTodaysRevenue(), HttpStatus.OK);
	}
	
	@GetMapping("/monthly")
	public ResponseEntity<?> getThisMonthRevenue(){
		return new ResponseEntity<>(monthlyRevenueService.getThisMonthRevenue(), HttpStatus.OK);
	}
}
