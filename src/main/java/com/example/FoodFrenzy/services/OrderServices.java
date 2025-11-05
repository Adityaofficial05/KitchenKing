package com.example.FoodFrenzy.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FoodFrenzy.entities.Orders;
import com.example.FoodFrenzy.entities.User;
import com.example.FoodFrenzy.repositories.OrderRepository;

@Service
public class OrderServices {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderServices(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Get all orders
    public List<Orders> getOrders() {
        return orderRepository.findAll();
    }

    // Save or update an order
    public Orders saveOrder(Orders order) {
        return orderRepository.save(order);
    }

    // Update specific order by id
    public Orders updateOrder(int id, Orders order) {
        Optional<Orders> existingOrder = orderRepository.findById(id);
        if (existingOrder.isPresent()) {
            order.setoId(id); // Ensure Orders entity has this method to set ID
            return orderRepository.save(order);
        } else {
            throw new IllegalArgumentException("Order with id " + id + " does not exist");
        }
    }

    // Delete order by id
    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    // Get orders for a specific user
    public List<Orders> getOrdersForUser(User user) {
        return orderRepository.findOrdersByUser(user);
    }

    // Get single order by id
    public Optional<Orders> getOrder(int orderId) {
        return orderRepository.findById(orderId);
    }

    // Cancel order: implement logic as needed
    public Optional<Orders> cancelOrder(int orderId) {
        Optional<Orders> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            Orders order = optionalOrder.get();
            // Example logic: add status field to Orders entity and set to CANCELLED
            // order.setStatus("CANCELLED");
            orderRepository.save(order);
            return Optional.of(order);
        }
        return Optional.empty();
    }
}
