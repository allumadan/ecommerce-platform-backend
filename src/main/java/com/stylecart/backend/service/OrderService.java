package com.stylecart.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stylecart.backend.dto.OrderRequest;
import com.stylecart.backend.dto.OrderResponse;
import com.stylecart.backend.entity.Orders;
import com.stylecart.backend.entity.Product;
import com.stylecart.backend.entity.User;
import com.stylecart.backend.exception.ProductNotFoundException;
import com.stylecart.backend.exception.UserNotFoundException;
import com.stylecart.backend.repository.OrderRepository;
import com.stylecart.backend.repository.ProductRepository;
import com.stylecart.backend.repository.UserRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public Orders placeOrder(OrderRequest request) {

    	User user = userRepository.findById(request.getUserId())
    	        .orElseThrow(() ->
    	                new UserNotFoundException("User Not Found"));

    	Product product = productRepository.findById(request.getProductId())
    	        .orElseThrow(() ->
    	                new ProductNotFoundException("Product Not Found"));
        Orders order = new Orders();

        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(request.getQuantity());

        double totalPrice =
                product.getPrice() * request.getQuantity();

        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }
    public OrderResponse convertToResponse(
            Orders order) {

        return new OrderResponse(
                order.getId(),
                order.getUser().getName(),
                order.getProduct().getName(),
                order.getQuantity(),
                order.getTotalPrice()
        );
    }
}