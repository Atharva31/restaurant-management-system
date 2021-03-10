package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.MenuDTO;
import com.app.dto.ResponseDTO;
import com.app.pojos.Menu;
import com.app.service.IMenuService;

@RestController
@RequestMapping("/menus")
public class MenuController {
	
	@Autowired
	private IMenuService menuService;
	
	public MenuController() {
		System.out.println("in ctor of "+getClass().getName());
	}
	
	//API
	@GetMapping
	public ResponseEntity<?> listAllMenus(){
		System.out.println("In List of All Menus");
		//invoke service layer method --
		List<Menu> menus = menuService.getAllMenus();
		if(menus != null)
			return new ResponseEntity<>(menus,HttpStatus.OK);
			//return new ResponseEntity<>(new ResponseDTO("success","List of all menus",menus),HttpStatus.OK);
		return new ResponseEntity<>("Menu List is Empty",HttpStatus.NO_CONTENT);
		//return new ResponseEntity<>(new ResponseDTO("Error","Menu List is Empty",null),HttpStatus.NO_CONTENT);
	}
	
	@PostMapping("/add")
	public ResponseEntity<?> addMenu(@RequestBody MenuDTO menu){
		System.out.println("in Add menu");
		return new ResponseEntity<>(menuService.addMenuDetails(menu), HttpStatus.OK);
	}
	
	@PutMapping("/{menuId}")
	public ResponseEntity<?> updateMenu(@PathVariable int menuId, @RequestBody Menu m)
	{
		System.out.println("in update menu "+menuId+" "+m);
		//	Menu updatedDetails = menuService.updateMenuDetails(menuId, m);
			return new ResponseEntity<>(menuService.updateMenuDetails(menuId, m),HttpStatus.OK);
			
	}
	
	@GetMapping("/{menuId}")
	public ResponseEntity<?> getMenuDetails(@PathVariable int menuId)
	{
		System.out.println("in get menu "+menuId);
		return new ResponseEntity<>(menuService.getMenuById(menuId),HttpStatus.OK);
	}
}
