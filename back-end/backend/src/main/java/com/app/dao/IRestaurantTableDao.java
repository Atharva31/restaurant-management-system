package com.app.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.pojos.BookingStatus;
import com.app.pojos.RestaurantTable;

public interface IRestaurantTableDao extends JpaRepository<RestaurantTable, Integer> {
	RestaurantTable findBytableNo(int tableNo);

	@Modifying
	@Query("update RestaurantTable t set t.customer=NULL where t.tableNo=:tableNo")
	void removeCustomerFromTable(@Param("tableNo") int tableNo);
	
//	@Query("select t from RestaurantTable t where t.status=:")
//	List<RestaurantTable> findAllFreeTable();
	
	List<RestaurantTable> findByStatus(BookingStatus status);
}
