package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.AdminResponseDTO;
import com.app.dto.LoginRequest;
import com.app.pojos.Administration;
import com.app.service.IAdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	 
	      @Autowired
	      private IAdminService adminService;
	      
	      
	      
	      @PostMapping("/login")
	      public ResponseEntity<?> validateAdmin( @RequestBody LoginRequest login)
	      {
	    	  Administration a=adminService.validateAdmin(login.getEmail(), login.getPassword());
	    	  System.out.println(a);
	    	  return new ResponseEntity<>(new AdminResponseDTO<>(a.getId(),a.getName(), a.getEmail(),a.getRole()), HttpStatus.OK);
	      }
	      
	      //Register Administration Person
	      @PostMapping("/register")
	      public ResponseEntity<?> registerAdmin(@RequestBody Administration admin){
	    	  System.out.println("In Register Admin " + admin);
	    	  return new ResponseEntity<>(adminService.registerAdmin(admin), HttpStatus.OK);
	      }
	 
	
	 
	
	
}
