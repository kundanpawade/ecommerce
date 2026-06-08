package com.ecommerce.ecommmerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommmerce.entity.Product;
import com.ecommerce.ecommmerce.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Product APIs")
@RestController
@RequestMapping("/products")
public class ProductController {

	 @Autowired
	    private ProductService service;

	    @PostMapping
	    public Product addProduct( @RequestBody Product product) {

	        return service.saveProduct(product);
	    }

	    @Operation(summary="Get all products")
	    @GetMapping
	    public List<Product> getAllProducts() {

	        return service.getAllProducts();
	    }

	    @GetMapping("/{id}")
	    public Product getProductById(@PathVariable Long id) {

	        return service.getProductById(id);
	    }

	    @PutMapping("/{id}")
	    public Product updateProduct(
	            @PathVariable Long id,
	            @RequestBody Product product) {

	        return service.updateProduct(
	                id,
	                product);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteProduct(
	            @PathVariable Long id) {

	        service.deleteProduct(id);

	        return "Product Deleted Successfully";
	    }

	    @GetMapping("/category/{category}")
	    public List<Product> getByCategory(
	            @PathVariable String category) {

	        return service.getProductsByCategory(
	                category);
	    }
}
