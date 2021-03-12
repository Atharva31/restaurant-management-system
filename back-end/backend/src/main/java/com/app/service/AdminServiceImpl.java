package com.app.service;

import java.util.ArrayList;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.custom_excs.AdminHandlingException;
import com.app.dao.IAdminDao;
import com.app.pojos.Administration;

@Service
@Transactional
public class AdminServiceImpl implements IAdminService,UserDetailsService {

	@Autowired
	private IAdminDao adminRepo;
	@Override
	public Administration validateAdmin(String email, String password) {
		Administration a= adminRepo.validateAdmin(email, password).get();
		System.out.println(a);
		return a;
	}
	@Override
	public Administration registerAdmin(Administration admin) {
		try {
		adminRepo.save(admin);
		return admin;
		}catch(RuntimeException ex) {
			throw new AdminHandlingException("Failed to Register Customer");
		}
		
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Administration user = adminRepo.findByUsername(username);
		if (user == null) {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
				new ArrayList());
	}
	
	
	
	
}
