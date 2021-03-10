package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.LoginRequest;
import com.app.pojos.Customer;
import com.app.service.IServiceCustomer;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	private IServiceCustomer customerService;

	public CustomerController() {
		System.out.println("In ctor of " + getClass().getClass().getName());

	}

	@PostMapping("/login")
	public ResponseEntity<?> validateCustomer(@RequestBody LoginRequest login,Model map) {
		System.out.println(login.getEmail() + "  " + login.getPassword());
		try {
			Customer c = customerService.validateCustomer(login.getEmail(), login.getPassword());
			System.out.println(c);
			return new ResponseEntity<>(c,HttpStatus.OK);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

}