package com.app.dto;

public class SupplierResponseDTO {
      
	 private String name;
	 private String ingredient;
	 private double price;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	

	public SupplierResponseDTO(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public String getIngredient() {
		return ingredient;
	}

	public void setIngredient(String ingredient) {
		this.ingredient = ingredient;
	}

	public SupplierResponseDTO(String name, String ingredient, double price) {
		this.name = name;
		this.ingredient = ingredient;
		this.price = price;
	}

	public SupplierResponseDTO() {
	}
	
	 

	@Override
	public String toString() {
		return "SupplierResponseDTO [name=" + name + ", price=" + price + "]";
	}
	 
	 
	 
}
