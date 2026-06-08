package com.ecommerce.ecommmerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommmerce.dto.LoginRequest;
import com.ecommerce.ecommmerce.entity.User;
import com.ecommerce.ecommmerce.repository.UserRepository;

@Service
public class UserService {
	@Autowired
    private UserRepository repo;

    public User register(User user){

        return repo.save(user);
    }

    public String login(LoginRequest request){

        User user =
        repo.findByEmail(request.getEmail());

        if(user==null){
            return "User Not Found";
        }

        if(user.getPassword()
                .equals(request.getPassword())){

            return "Login Success";
        }

        return "Invalid Password";
    }
}
