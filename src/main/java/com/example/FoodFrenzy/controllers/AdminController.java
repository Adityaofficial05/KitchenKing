package com.example.FoodFrenzy.controllers;

import java.security.Principal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.FoodFrenzy.count.*;
import com.example.FoodFrenzy.entities.*;
import com.example.FoodFrenzy.loginCredentials.*;
import com.example.FoodFrenzy.services.*;
import jakarta.validation.Valid;
// ... all imports remain unchanged

@Controller
public class AdminController {
    @Autowired
    private UserServices services;
    @Autowired
    private AdminServices adminServices;
    @Autowired
    private ProductServices productServices;
    @Autowired
    private OrderServices orderServices;

    private String email;
    private User user;

    @PostMapping("/adminLogin")
    public String getAllData(@ModelAttribute("adminLogin") AdminLogin login, Model model) {
        String email = login.getEmail();
        String password = login.getPassword();
        if (adminServices.validateAdminCredentials(email, password)) {
            return "redirect:/admin/services";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "Login";
        }
    }

    @PostMapping("/userLogin")
    public String userLogin(@ModelAttribute("userLogin") UserLogin login, Model model) {
        email = login.getUserEmail();
        String password = login.getUserPassword();
        if (services.validateLoginCredentials(email, password)) {
            // Unwrap Optional<User> here
            user = services.getUserByEmail(email).orElse(null);
            if (user == null) {
                model.addAttribute("error2", "User not found");
                return "Login";
            }
            List<Orders> orders = orderServices.getOrdersForUser(user);
            model.addAttribute("orders", orders);
            model.addAttribute("name", user.getUname());
            return "BuyProduct";
        } else {
            model.addAttribute("error2", "Invalid email or password");
            return "Login";
        }
    }

    @PostMapping("/product/search")
    public String seachHandler(@RequestParam("productName") String name, Model model) {
        Product product = productServices.getProductByName(name);
        List<Orders> orders = (user != null) ? orderServices.getOrdersForUser(user) : List.of();
        model.addAttribute("orders", orders);
        if (product == null) {
            model.addAttribute("message", "SORRY...!  Product Unavailable");
            model.addAttribute("product", null);
            return "BuyProduct";
        }
        model.addAttribute("product", product);
        return "BuyProduct";
    }

    @GetMapping("/admin/services")
    public String returnBack(Model model) {
        List<User> users = services.getAllUser();
        List<Admin> admins = adminServices.getAll();
        List<Product> products = productServices.getAllProducts();
        List<Orders> orders = orderServices.getOrders();
        model.addAttribute("users", users);
        model.addAttribute("admins", admins);
        model.addAttribute("products", products);
        model.addAttribute("orders", orders);
        return "Admin_Page";
    }

    @GetMapping("/addAdmin")
    public String addAdminPage() {
        return "Add_Admin";
    }

    @PostMapping("/addingAdmin")
    public String addAdmin(@ModelAttribute Admin admin) {
        this.adminServices.addAdmin(admin);
        return "redirect:/admin/services";
    }

    @GetMapping("/updateAdmin/{adminId}")
    public String update(@PathVariable("adminId") int id, Model model) {
        // .getAdmin returns Optional<Admin>
        Admin admin = adminServices.getAdmin(id).orElse(null);
        if (admin == null) {
            model.addAttribute("error", "Admin not found!");
            return "error";
        }
        model.addAttribute("admin", admin);
        return "Update_Admin";
    }

    @GetMapping("/updatingAdmin/{id}")
    public String updateAdmin(@ModelAttribute Admin admin, @PathVariable("id") int id) {
        this.adminServices.update(admin, id);
        return "redirect:/admin/services";
    }

    @GetMapping("/deleteAdmin/{id}")
    public String deleteAdmin(@PathVariable("id") int id) {
        this.adminServices.delete(id);
        return "redirect:/admin/services";
    }

    @GetMapping("/addProduct")
    public String addProduct() {
        return "Add_Product";
    }

    @GetMapping("/updateProduct/{productId}")
    public String updateProduct(@PathVariable("productId") int id, Model model) {
        Product product = productServices.getProduct(id).orElse(null);
        if (product == null) {
            model.addAttribute("error", "Product not found!");
            return "error";
        }
        model.addAttribute("product", product);
        return "Update_Product";
    }

    @GetMapping("/addUser")
    public String addUser() {
        return "Add_User";
    }

    @GetMapping("/updateUser/{userId}")
    public String updateUserPage(@PathVariable("userId") int id, Model model) {
        User user = services.getUser(id).orElse(null);
        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "error";
        }
        model.addAttribute("user", user);
        return "Update_User";
    }

    @PostMapping("/product/order")
    public String orderHandler(@ModelAttribute() Orders order, Model model) {
        double totalAmount = Logic.countTotal(order.getoPrice(), order.getoQuantity());
        order.setTotalAmmout(totalAmount);
        order.setUser(user);
        order.setOrderDate(new Date());
        this.orderServices.saveOrder(order);
        model.addAttribute("amount", totalAmount);
        return "Order_success";
    }

    @GetMapping("/product/back")
    public String back(Model model) {
        List<Orders> orders = (user != null) ? orderServices.getOrdersForUser(user) : List.of();
        model.addAttribute("orders", orders);
        return "BuyProduct";
    }
}
