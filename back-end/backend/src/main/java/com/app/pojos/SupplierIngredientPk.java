package com.app.pojos;

import java.io.Serializable;

import javax.persistence.Embeddable;

@Embeddable
public class SupplierIngredientPk implements Serializable {

	
	private int supplier;

	
	private int ingredient;

	public SupplierIngredientPk() {
		// TODO Auto-generated constructor stub
	}

	public int getSupplier() {
		return supplier;
	}

	public void setSupplier(int supplier) {
		this.supplier = supplier;
	}

	public int getIngredient() {
		return ingredient;
	}

	public void setIngredient(int ingredient) {
		this.ingredient = ingredient;
	}

	public SupplierIngredientPk(int supplier, int ingredient) {
		this.supplier = supplier;
		this.ingredient = ingredient;
	}

	@Override
	public String toString() {
		return "SupplierIngredientPk [supplier=" + supplier + ", ingredient=" + ingredient + "]";
	}

	
	
	
	
}
