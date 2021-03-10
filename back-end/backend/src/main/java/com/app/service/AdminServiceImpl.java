package com.app.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.custom_excs.AdminHandlingException;
import com.app.dao.IAdminDao;
import com.app.pojos.Administration;

@Service
@Transactional
public class AdminServiceImpl implements IAdminService {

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
	
	
	
	
}
