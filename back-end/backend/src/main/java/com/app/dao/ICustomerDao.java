package com.app.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.pojos.Customer;

public interface ICustomerDao extends JpaRepository<Customer, Integer> {

//	   Optional<Customer> findByEmailAndPassword(String email,String password);

	@Query("select c from Customer c left outer join fetch c.orders where c.email=:em and c.password=:pw")
	Optional<Customer> validateCustomer(@Param("em") String email, @Param("pw") String password);

	Customer findByUsername(String username);
}
