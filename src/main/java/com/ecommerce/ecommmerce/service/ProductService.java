package com.ecommerce.ecommmerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommmerce.entity.Product;
import com.ecommerce.ecommmerce.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
    private ProductRepository repo;

    public Product saveProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product Not Found"));
    }

    public Product updateProduct(Long id,
                                 Product product) {

        Product existing =
                getProductById(id);

        existing.setName(product.getName());
        existing.setDescription(
                product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setCategory(
                product.getCategory());
        existing.setImageUrl(
                product.getImageUrl());

        return repo.save(existing);
    }

    public void deleteProduct(Long id) {

        repo.deleteById(id);
    }

    public List<Product> getProductsByCategory(
            String category) {

        return repo.findByCategory(category);
    }
}
