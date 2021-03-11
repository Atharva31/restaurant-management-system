<<<<<<< HEAD
package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.ICartDao;
import com.app.dao.ICustomerDao;
import com.app.dao.IMenuDao;
import com.app.dto.CartDTO;
import com.app.pojos.Cart;
import com.app.pojos.CartPk;
import com.app.pojos.Customer;
import com.app.pojos.Menu;

@Service
@Transactional
public class CartServiceImpl implements ICartService {
	
	@Autowired
	private ICartDao cartRepo;
	
	@Autowired
	private ICustomerDao custRepo;
	
	@Autowired
	private IMenuDao menuRepo;

	@Override
	public String addToCart(CartDTO cartDto) {
		Customer c = custRepo.getOne(cartDto.getCustId());
		Menu m = menuRepo.getOne(cartDto.getMenuId());
		cartRepo.save(new Cart(c, m, cartDto.getQty())); 
		return "Added to cart";
	}

	@Override
	public String deleteFromCart(int custId, int menuId) {
		cartRepo.deleteById(new CartPk(custId, menuId));
		return "Removed Item From Cart";
	}
	
	

}
=======
package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.ICartDao;
import com.app.dao.ICustomerDao;
import com.app.dao.IMenuDao;
import com.app.dto.CartDTO;
import com.app.pojos.Cart;
import com.app.pojos.Customer;
import com.app.pojos.Menu;

@Service
@Transactional
public class CartServiceImpl implements ICartService {
	
	@Autowired
	private ICartDao cartRepo;
	
	@Autowired
	private ICustomerDao custRepo;
	
	@Autowired
	private IMenuDao menuRepo;

	@Override
	public String addToCart(CartDTO cartDto) {
		Customer c = custRepo.getOne(cartDto.getCustId());
		Menu m = menuRepo.getOne(cartDto.getMenuId());
		cartRepo.save(new Cart(c, m, cartDto.getQty())); 
		return "Added to cart";
	}

}
>>>>>>> 02fe4d5852c2941d6f11af297ced0703d3bbad60
