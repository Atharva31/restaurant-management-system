package com.app.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.custom_excs.AdminHandlingException;
import com.app.dao.IAdminDao;
import com.app.dao.IIngredientDao;
import com.app.dao.IStockDao;
import com.app.dto.IngredientDTO;
import com.app.dto.StockDTO;
import com.app.pojos.AdminRoles;
import com.app.pojos.Administration;
import com.app.pojos.Ingredient;
import com.app.pojos.Stock;

@Service
@Transactional
@Primary
public class AdminServiceImpl implements IAdminService, UserDetailsService {

	@Autowired
	private IAdminDao adminRepo;

	@Autowired
	private IStockDao stockRepo;

	@Autowired
	private IIngredientDao ingredientService;

	@Override
	public Administration validateAdmin(String email, String password) {
		Administration a = adminRepo.validateAdmin(email, password).get();
		System.out.println(a);
		return a;
	}

	@Override
	public Administration registerAdmin(Administration admin) {
		try {
			adminRepo.save(admin);
			return admin;
		} catch (RuntimeException ex) {
			throw new AdminHandlingException("Failed to Register Customer");
		}

	}

	@Override
	public List<StockDTO> getAllStock() {
		List<StockDTO> stocks = new ArrayList<StockDTO>();
		List<Ingredient> ingredients = ingredientService.findAll();

		List<IngredientDTO> list = new ArrayList<IngredientDTO>();
		for (Ingredient ingredient : ingredients) {

			list.add(new IngredientDTO(ingredient.getId(), ingredient.getName()));
		}

		for (IngredientDTO ingredientDTO : list) {
			Stock s = stockRepo.getOne(ingredientDTO.getId());

			stocks.add(new StockDTO(ingredientDTO.getId(), ingredientDTO.getName(), s.getQty()));
		}

		return stocks;

	}

	@Override
	public String addStock(StockDTO s) {

		Stock stock = stockRepo.getOne(s.getId());
		try {
			stock.setQty(s.getQty() + stock.getQty());
			stockRepo.save(stock);
			return "Stock updated successfully";
		} catch (Exception e) {
			return "fail to add stock";
		}

	}
	
	public List<Administration> getAll(AdminRoles role)
	{
		return adminRepo.findAllByRole(role);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Administration user = adminRepo.findByUsername(username);
		if (user == null) {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
				new ArrayList<>());
	}
	
	
	

}
