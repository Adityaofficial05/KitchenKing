package com.example.FoodFrenzy.controllers;

import com.example.FoodFrenzy.entities.Orders;
import com.example.FoodFrenzy.entities.User;
import com.example.FoodFrenzy.services.OrderServices;
import com.example.FoodFrenzy.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderServices orderServices;
    private final UserServices userServices;

    @Autowired
    public OrderController(OrderServices orderServices, UserServices userServices) {
        this.orderServices = orderServices;
        this.userServices = userServices;
    }

    // List all orders for admin
    @GetMapping("/admin")
    public String listAllOrders(Model model) {
        List<Orders> orders = orderServices.getOrders();
        model.addAttribute("orders", orders);
        return "orders_admin";
    }

    // List orders for a specific user
    @GetMapping("/user/{userId}")
    public String listUserOrders(@PathVariable int userId, Model model) {
        Optional<User> optionalUser = userServices.getUser(userId);
        if (optionalUser.isEmpty()) {
            model.addAttribute("error", "User not found!");
            return "error";
        }
        User user = optionalUser.get();
        List<Orders> orders = orderServices.getOrdersForUser(user);
        model.addAttribute("user", user);
        model.addAttribute("orders", orders);
        return "orders_user";
    }

    // Show order placement form
    @GetMapping("/place")
    public String showOrderForm(Model model) {
        model.addAttribute("order", new Orders());
        return "order_form";
    }

    // Handle order placement
    @PostMapping("/place")
    public String placeOrder(@Valid @ModelAttribute("order") Orders order, BindingResult result,
                             @RequestParam int userId, Model model) {
        if (result.hasErrors()) {
            return "order_form";
        }
        Optional<User> optionalUser = userServices.getUser(userId);
        if (optionalUser.isEmpty()) {
            model.addAttribute("error", "User not found!");
            return "order_form";
        }
        User user = optionalUser.get();
        order.setUser(user);
        orderServices.saveOrder(order);
        model.addAttribute("message", "Order placed successfully!");
        return "redirect:/orders/user/" + userId;
    }

    // Cancel order by orderId
    @PostMapping("/cancel/{orderId}")
    public String cancelOrder(@PathVariable int orderId, Model model) {
        orderServices.cancelOrder(orderId);
        return "redirect:/orders/admin";
    }
}
