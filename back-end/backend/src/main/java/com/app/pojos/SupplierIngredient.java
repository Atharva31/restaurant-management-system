package com.app.pojos;

import java.io.Serializable;

import javax.persistence.*;

@Entity
@Table(name = "supplier_ingredient")
public class SupplierIngredient implements Serializable {

	@EmbeddedId
	private SupplierIngredientPk id;

	@ManyToOne
	@MapsId("supplier_id") // This is the name of attr in EmployerDeliveryAgentPK class
	@JoinColumn(name = "SUPPLIER_ID")
	private Administration supplier;

	@ManyToOne
	@MapsId("ingredient_id") // This is the name of attr in EmployerDeliveryAgentPK class
	@JoinColumn(name = "INGREDIENT_ID")
	private Ingredient ingredient;

	@Column(name = "price")
	private double price;
}
