package com.app.pojos;

import java.io.Serializable;

import javax.persistence.*;

@Embeddable
public class SupplierIngredientPk implements Serializable {

	@Column(name = "SUPPLIER_ID")
	private int supplier_id;

	@Column(name = "INGREDIENT_ID")
	private int ingredient_id;
}
