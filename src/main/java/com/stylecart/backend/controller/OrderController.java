package com.stylecart.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.stylecart.backend.dto.OrderRequest;
import com.stylecart.backend.dto.OrderResponse;
import com.stylecart.backend.entity.Orders;
import com.stylecart.backend.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public OrderResponse placeOrder(
            @RequestBody OrderRequest request) {

        Orders order =
                orderService.placeOrder(request);

        return orderService.convertToResponse(order);
    }    

    @GetMapping
    public List<Orders> getAllOrders() {

        return orderService.getAllOrders();
    }
}