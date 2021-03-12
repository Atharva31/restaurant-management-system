package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.service.IDailyRevenueService;

@RestController
@RequestMapping("/revenue")
public class RevenueController {
	
	@Autowired
	private IDailyRevenueService dailyRevenueService;
	
	@GetMapping("/daily")
	public ResponseEntity<?> getTodaysRevenue(){
		return new ResponseEntity<>(dailyRevenueService.getTodaysRevenue(), HttpStatus.OK);
	}
}
