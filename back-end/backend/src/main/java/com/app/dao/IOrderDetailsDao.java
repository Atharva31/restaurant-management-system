package com.app.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.pojos.OrderDetails;

public interface IOrderDetailsDao extends JpaRepository<OrderDetails, Integer> {

	
	@Query("select o from OrderDetails o where o.order.id=:id")
	List<OrderDetails> findByOrderId(@Param("id") int id);
	
	@Query("select o from OrderDetails o where o.chef.id=:id")
	List<OrderDetails> findByChefId(@Param("id") int id);
}
