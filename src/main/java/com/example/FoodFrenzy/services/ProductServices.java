package com.example.FoodFrenzy.services;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FoodFrenzy.entities.Product;
import com.example.FoodFrenzy.repositories.ProductRepository;

@Service
public class ProductServices {

    @Autowired
    private ProductRepository productRepository;

    // Add new product
    public void addProduct(Product p) {
        productRepository.save(p);
    }

    // Get all products
    public List<Product> getAllProducts() {
        return (List<Product>) productRepository.findAll();
    }

    // Get product by id safely
    public Product getProduct(int id) {
        Optional<Product> optional = productRepository.findById(id);
        return optional.orElse(null);  // null if not found
    }

    // Update product: check existence before saving new data
    public void updateProduct(@Valid Product updatedProduct, int productId) {
        Optional<Product> optional = productRepository.findById(productId);
        if (optional.isPresent()) {
            Product existingProduct = optional.get();
            existingProduct.setPname(updatedProduct.getPname());
            existingProduct.setPrice(updatedProduct.getPrice());
            existingProduct.setDescription(updatedProduct.getDescription());
            productRepository.save(existingProduct);
        } else {
            throw new IllegalArgumentException("Product with id " + productId + " does not exist.");
        }
    }


    // Delete product by id
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // Find product by name, return null if not found
    public Product getProductByName(String name) {
        return productRepository.findByPname(name);
    }
}