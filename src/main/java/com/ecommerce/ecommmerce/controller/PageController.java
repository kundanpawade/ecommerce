package com.ecommerce.ecommmerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

	@GetMapping("/")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}

	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	@GetMapping("/cart")
	public String cartPage() {
		return "cart";
	}

	@GetMapping("/orders")
	public String ordersPage() {
		return "orders";
	}

	@GetMapping("/product")
	public String productPage() {
		return "product-details";
	}
}