package com.app.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Orders;

public interface IOrderDao extends JpaRepository<Orders, Integer> {

}
