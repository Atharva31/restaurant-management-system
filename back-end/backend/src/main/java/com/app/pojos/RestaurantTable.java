package com.app.pojos;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Restaurant_table")
public class RestaurantTable extends BaseEntity{

	@Column(unique = true)
	private int table_no;
	
	@OneToOne
	private Administration waiter;
	
	private int capacity;
	
	private BookingStatus status;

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

	

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}

	public RestaurantTable(int table_no, Administration waiter, int capacity, BookingStatus status) {
		super();
		this.table_no = table_no;
		this.waiter = waiter;
		this.capacity = capacity;
		this.status = status;
	}

	public RestaurantTable() {
		super();
	}
	
	
	
}
