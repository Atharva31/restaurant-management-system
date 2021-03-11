package com.app.service;

import com.app.dto.CartDTO;

public interface ICartService {
	String addToCart(CartDTO cartDto);
	
	String deleteFromCart(int custId, int menuId);
}
