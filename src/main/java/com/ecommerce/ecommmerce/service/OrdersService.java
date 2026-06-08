package com.ecommerce.ecommmerce.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommmerce.entity.Orders;
import com.ecommerce.ecommmerce.repository.OrdersRepository;

@Service
public class OrdersService {

    @Autowired
    private OrdersRepository repo;

    public Orders placeOrder(Orders order) {

        order.setOrderDate(LocalDate.now());

        order.setStatus("PLACED");

        return repo.save(order);
    }

    public List<Orders> getOrderHistory(
            Long userId) {

        return repo.findByUserId(userId);
    }
}
