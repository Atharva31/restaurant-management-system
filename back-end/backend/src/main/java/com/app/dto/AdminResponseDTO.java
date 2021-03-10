package com.app.dto;

import com.app.pojos.AdminRoles;

public class AdminResponseDTO<T> {
	private int id;
	private String name;
	private String email;
	private AdminRoles role;
	public AdminResponseDTO() {
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
		this.name = name;
		this.email = email;
		this.role = role;
	}
	public void setRole(AdminRoles role) {
		this.role = role;
	}
	
	@Override
	public String toString() {
		return "AdminResponseDTO [name=" + name + ", email=" + email + ", role=" + role + "]";
	}
	
	

}
