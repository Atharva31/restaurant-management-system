package com.app.pojos;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.Table;

@Entity
@Table(name = "cart")
public class Cart implements Serializable {

	@EmbeddedId
	private CartPk id;

	@ManyToOne
	@MapsId("customer_id") // This is the name of attr in CartPK class
	@JoinColumn(name = "customer_id")
	private Customer customer;

	@ManyToOne
	@MapsId("menu_id") // This is the name of attr in CartPK class
	@JoinColumn(name = "menu_id")
	private Menu menu;

	@Column(name = "quantity")
	private double quantity;
}
