package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.TableDTO;
import com.app.pojos.RestaurantTable;
import com.app.service.ITableService;

@RestController
@RequestMapping("/table")
public class TableController {

	@Autowired
	private ITableService tService;
	
	public TableController() {
		
	}
	
	@GetMapping
	ResponseEntity<?> getAllTableList(){
		System.out.println("in get all tables list ");
		List<RestaurantTable> tables = tService.getTableList();
		if(tables.isEmpty())
			 return new ResponseEntity<>("Table List is Empty",HttpStatus.OK);
			
		return new ResponseEntity<>(tables,HttpStatus.OK);
	}
	
	@PostMapping("/add")
	ResponseEntity<?> addTable(@RequestBody TableDTO table)
	{
		System.out.println("in add Table ");
		return new ResponseEntity<>(tService.addTableDetails(table),HttpStatus.OK);
	}
	
	@PutMapping("/book")
	ResponseEntity<?> bookTable(@RequestBody TableDTO table)
	{
		System.out.println("in Book Table...");
		return new ResponseEntity<>(tService.bookTable(table),HttpStatus.OK);
	}
}
