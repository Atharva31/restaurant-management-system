package com.app.service;

import com.app.pojos.Administration;

public interface IAdminService {
        
	 public Administration validateAdmin(String email,String password);
	 
	 public Administration registerAdmin(Administration admin);
}
