package com.app.dto;

import com.app.pojos.AdminRoles;

public class AdminResponseDTO<T> {
	private int id;
	private String username;
	private String email;
	private AdminRoles role;
	public AdminResponseDTO() {
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return username;
	}
	public void setName(String name) {
		this.username = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public AdminRoles getRole() {
		return role;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public AdminResponseDTO(int id, String name, String email, AdminRoles role) {
		super();
		this.id = id;
		this.username = name;
		this.email = email;
		this.role = role;
	}
	public void setRole(AdminRoles role) {
		this.role = role;
	}
	
	@Override
	public String toString() {
		return "AdminResponseDTO [name=" + username + ", email=" + email + ", role=" + role + "]";
	}
	
	

}
