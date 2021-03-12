package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.SupplierDTO;
import com.app.service.SupplierServiceImpl;

@RestController
@RequestMapping("/supplier")
public class SupplierController {

	@Autowired
	private SupplierServiceImpl supplierService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addNewIngredient(@RequestBody SupplierDTO supplier)
	{
		return new ResponseEntity<>(supplierService.addSupplierIngredient(supplier), HttpStatus.OK);
                    		
		
	}
	
}
