package com.ecommerce.ecommmerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommmerce.entity.Cart;
import com.ecommerce.ecommmerce.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService service;

    @PostMapping
    public Cart addToCart(
            @RequestBody Cart cart) {

        return service.addToCart(cart);
    }

    @GetMapping("/{userId}")
    public List<Cart> getCart(
            @PathVariable Long userId) {

        return service.getUserCart(userId);
    }

    @DeleteMapping("/{id}")
    public String removeFromCart(
            @PathVariable Long id) {

        service.removeFromCart(id);

        return "Item Removed From Cart";
    }
}
