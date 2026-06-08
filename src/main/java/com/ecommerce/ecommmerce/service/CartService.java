package com.ecommerce.ecommmerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommmerce.entity.Cart;
import com.ecommerce.ecommmerce.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    public Cart addToCart(Cart cart) {

        return repo.save(cart);
    }

    public List<Cart> getUserCart(Long userId) {

        return repo.findByUserId(userId);
    }

    public void removeFromCart(Long id) {

    Cart cart = repo.findById(id).orElseThrow(() -> new RuntimeException("Cart Item Not Found"));

    	    repo.delete(cart);
    }
}