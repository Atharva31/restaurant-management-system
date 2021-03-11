package com.app.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.RestaurantTable;

public interface IRestaurantTableDao extends JpaRepository<RestaurantTable, Integer> {
	RestaurantTable findBytableNo(int tableNo);
}
