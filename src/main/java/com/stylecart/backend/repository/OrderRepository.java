package com.stylecart.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stylecart.backend.entity.Orders;

public interface OrderRepository
        extends JpaRepository<Orders, Long> {

}