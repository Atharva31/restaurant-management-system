package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.config.JwtTokenUtil;
import com.app.model.JwtRequest;
import com.app.model.JwtResponse;
import com.app.pojos.Customer;
import com.app.pojos.Feedback;
import com.app.service.IServiceCustomer;
import com.app.service.IOrderService;
import com.app.dto.OrderResponseDTO;

@RestController
@RequestMapping("/customer")
@CrossOrigin
public class CustomerController {

	public CustomerController() {
		System.out.println("In ctor of " + getClass().getClass().getName());

	}
	
	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private IServiceCustomer customerService;

	@Autowired
	private PasswordEncoder bcryptEncoder;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private IOrderService orderService;

	@PostMapping("/register")
	public ResponseEntity<?> registerCustomer(@RequestBody Customer customer) {
		System.out.println("Customer is " + customer);
		Customer c = new Customer(customer.getName(), customer.getUsername(), customer.getContact(),
				customer.getEmail(), bcryptEncoder.encode(customer.getPassword()), customer.getAddress());
		return new ResponseEntity<>(customerService.registerCustomer(c), HttpStatus.OK);

	}

	@PostMapping("/login")
	public ResponseEntity<?> validateCustomer(@RequestBody JwtRequest login) {
		 try {
				authenticate(login.getUsername(), login.getPassword());
			} catch (Exception e) {
				
				e.printStackTrace();
			}

	  		final UserDetails userDetails = customerService
	  				.loadUserByUsername(login.getUsername());

	  		final String token = jwtTokenUtil.generateToken(userDetails);

	  		return ResponseEntity.ok(new JwtResponse(token));
	}
	
	@PostMapping("/feedback")
	public ResponseEntity<?> addFeedBack(@RequestBody Feedback feedback)
	{
		return new ResponseEntity<>(customerService.addFeedBack(feedback),HttpStatus.OK);
	}
	
	@GetMapping("/getallorders/{custId}")
	public ResponseEntity<?> getAllOrders(@PathVariable int custId) {
                  OrderResponseDTO or=new OrderResponseDTO(orderService.getAllOrders(custId));
		 return new ResponseEntity<>(or,HttpStatus.OK);
	}

	private void authenticate(String username, String password) throws Exception {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (DisabledException e) {
			throw new Exception("USER_DISABLED", e);
		} catch (BadCredentialsException e) {
			throw new Exception("INVALID_CREDENTIALS", e);
		}
	}
	
	@GetMapping("/paybill/{custId}")
	public ResponseEntity<?> payBill(@PathVariable int custId){
		return new ResponseEntity<>(customerService.payBill(custId), HttpStatus.OK);
	}
	
	@GetMapping("/get/{custId}")
	public ResponseEntity<?> getCustomerDetails(@PathVariable int custId){
		return new ResponseEntity<>(customerService.getCustomerDetails(custId).get(), HttpStatus.OK);
	}

	@PutMapping("/update/{custId}")
	public ResponseEntity<?> updateCustomer(@PathVariable int custId, @RequestBody Customer c){
		System.out.println("in update Customer "+custId+" "+c);
		return new ResponseEntity<>(customerService.updateCustomerDetails(custId, c), HttpStatus.OK);
	}
	
}



