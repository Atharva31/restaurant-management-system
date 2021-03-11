package com.app.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Cart;
import com.app.pojos.CartPk;

public interface ICartDao extends JpaRepository<Cart, CartPk> {

}
