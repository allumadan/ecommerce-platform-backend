package com.stylecart.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stylecart.backend.dto.CartRequest;
import com.stylecart.backend.entity.Cart;
import com.stylecart.backend.entity.Product;
import com.stylecart.backend.entity.User;
import com.stylecart.backend.exception.UserNotFoundException;
import com.stylecart.backend.repository.CartRepository;
import com.stylecart.backend.repository.ProductRepository;
import com.stylecart.backend.repository.UserRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public Cart addToCart(CartRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                new UserNotFoundException(
                        "User Not Found"));

        Product product = productRepository
                .findById(request.getProductId())
                .orElseThrow();

        Cart cart = new Cart();

        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(request.getQuantity());

        return cartRepository.save(cart);
    }
}