package com.ecommerce.ecommmerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommmerce.dto.LoginRequest;
import com.ecommerce.ecommmerce.entity.User;
import com.ecommerce.ecommmerce.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(
            @RequestBody User user){

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request){

        return service.login(request);
    }
}
