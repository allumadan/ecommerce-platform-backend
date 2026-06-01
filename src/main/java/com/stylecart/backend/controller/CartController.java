package com.stylecart.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.stylecart.backend.dto.CartRequest;
import com.stylecart.backend.entity.Cart;
import com.stylecart.backend.service.CartService;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping
    public Cart addToCart(@RequestBody CartRequest request) {

        return cartService.addToCart(request);
    }
}