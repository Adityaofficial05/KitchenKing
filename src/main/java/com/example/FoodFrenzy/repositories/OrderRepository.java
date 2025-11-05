package com.example.FoodFrenzy.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FoodFrenzy.entities.Orders;
import com.example.FoodFrenzy.entities.User;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {

    // Custom finder to get list of orders by user
    List<Orders> findOrdersByUser(User user);
}
