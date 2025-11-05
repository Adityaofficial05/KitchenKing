package com.example.FoodFrenzy.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FoodFrenzy.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Finder method to locate product by product name
    Product findByPname(String pname);
}
