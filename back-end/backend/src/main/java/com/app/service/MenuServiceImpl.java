package com.app.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.custom_excs.MenuHandlingException;
import com.app.dao.IIngredientDao;
import com.app.dao.IMenuDao;
import com.app.dto.MenuDTO;
import com.app.pojos.Ingredient;
import com.app.pojos.Menu;

@Service
@Transactional
public class MenuServiceImpl implements IMenuService {

	@Autowired
	private IMenuDao menuDao;

	@Autowired
	private IIngredientDao iDao;
	
	@Override
	public List<Menu> getAllMenus() {
		System.out.println("Menu Service Impl : "+getClass().getName());
		return menuDao.findAll();
		//return menuDao.searchMenu().get();
	}

	@Override
	public String addMenuDetails(MenuDTO menu) {
		try {
			Menu m = new Menu(menu.getMenuName(), menu.getPrice(), menu.getCategory());
			System.out.println("Menu Service Impl : "+getClass().getName());
			
			List<Ingredient> ingredients = iDao.findByNameIn(menu.getIngredientNames());
			boolean added = m.getIngredients().addAll(ingredients);
//		menu.getIngredients().add(menu.)
			menuDao.save(m);
			return "menu added";
		} catch(RuntimeException ex) {
			throw new MenuHandlingException("Failed to Add Menu Item");
		}
	}

	@Override
	public Menu updateMenuDetails(int menuId, Menu mn) {
		System.out.println("Menu Service Impl : "+getClass().getName());
		Optional<Menu> m = menuDao.findById(menuId);
		Menu menu = m.get();
		menu.setMenuName(mn.getMenuName());
		menu.setCategory(mn.getCategory());
		menu.setPrice(mn.getPrice());
		return menu;
	}

	@Override
	public Optional<Menu> getMenuById(int menuId) {
		System.out.println("Menu Service Impl : "+getClass().getName());
		return menuDao.findById(menuId);
	}
	
	
}
