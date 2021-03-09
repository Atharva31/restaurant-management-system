package com.app.pojos;


import javax.persistence.Column;
import javax.persistence.OneToOne;

public class RestaurantTable extends BaseEntity{

	@Column(unique = true)
	private int table_no;
	
	@OneToOne
	private Administration waiter;
	
	private int capacity;
	
	private String status;

	public int getTable_no() {
		return table_no;
	}

	public void setTable_no(int table_no) {
		this.table_no = table_no;
	}

	public Administration getWaiter() {
		return waiter;
	}

	public void setWaiter(Administration waiter) {
		this.waiter = waiter;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public RestaurantTable(int table_no, Administration waiter, int capacity, String status) {
		super();
		this.table_no = table_no;
		this.waiter = waiter;
		this.capacity = capacity;
		Status = status;
	}

	public RestaurantTable() {
		super();
	}
	
	
	
}
