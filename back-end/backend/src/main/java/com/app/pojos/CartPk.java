package com.app.pojos;

import java.io.Serializable;

import javax.persistence.*;

@Embeddable
public class CartPk implements Serializable {

	@Column(name = "CUSTOMER_ID")
	private int customer_id;

	@Column(name = "MENU_ID")
	private int menu_id;
}
