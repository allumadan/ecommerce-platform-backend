package com.stylecart.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stylecart.backend.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

}