package com.app.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.pojos.Orders;

public interface IOrderDao extends JpaRepository<Orders, Integer> {

	
	@Query("select o From Orders o where o.customer.id=:id")
	Optional<Orders> findByCustomer(@Param("id") int id);

}
