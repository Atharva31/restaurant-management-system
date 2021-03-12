package com.app.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.app.pojos.Administration;

public interface IAdminService {

	public Administration validateAdmin(String email, String password);

	public Administration registerAdmin(Administration admin);

	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
}
