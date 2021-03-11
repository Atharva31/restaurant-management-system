<<<<<<< HEAD
package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.CartDTO;
import com.app.service.ICartService;

@RestController
@RequestMapping("/cart")
public class CartController {
	
	@Autowired
	private ICartService cartService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addToCart(@RequestBody CartDTO cartDto){
		System.out.println("int add to Cart " + cartDto);
		return ResponseEntity.ok(cartService.addToCart(cartDto));
	}
	
	@DeleteMapping("/delete/{custId}/{menuId}")
	public ResponseEntity<?> deleteFromCart(@PathVariable int custId, @PathVariable int menuId){
		
		return new ResponseEntity<>(cartService.deleteFromCart(custId, menuId), HttpStatus.OK);
	}
	
}
=======
package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.CartDTO;
import com.app.pojos.Cart;
import com.app.service.ICartService;

@RestController
@RequestMapping("/cart")
public class CartController {
	
	@Autowired
	private ICartService cartService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addToCart(@RequestBody CartDTO cartDto){
		System.out.println("int add to Cart " + cartDto);
		return ResponseEntity.ok(cartService.addToCart(cartDto));
	}
}
>>>>>>> 02fe4d5852c2941d6f11af297ced0703d3bbad60
