package com.ecommerce.ecommmerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommmerce.entity.Orders;
import com.ecommerce.ecommmerce.service.OrdersService;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    @Autowired
    private OrdersService service;

    @PostMapping
    public Orders placeOrder(
            @RequestBody Orders order) {

        return service.placeOrder(order);
    }

    @GetMapping("/{userId}")
    public List<Orders> getOrderHistory(
            @PathVariable Long userId) {

        return service.getOrderHistory(userId);
    }
}
