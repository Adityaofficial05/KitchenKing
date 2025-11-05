package com.example.FoodFrenzy.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.FoodFrenzy.entities.Product;
import com.example.FoodFrenzy.loginCredentials.AdminLogin;
import com.example.FoodFrenzy.services.ProductServices;

@Controller
public class HomeController {

    @Autowired
    private ProductServices productServices;

    @GetMapping(value = {"/home", "/"})
    public String home() {
        return "Home";  // Resolves to src/main/resources/templates/Home.html
    }

    @GetMapping("/products")
    public String products(Model model) {
        List<Product> allProducts = productServices.getAllProducts();
        model.addAttribute("products", allProducts);
        return "Products"; // Resolves to src/main/resources/templates/Products.html
    }

    @GetMapping("/location")
    public String location() {
        return "Locate_us"; // Resolves to src/main/resources/templates/Locate_us.html
    }

    @GetMapping("/about")
    public String about() {
        return "About"; // Resolves to src/main/resources/templates/About.html
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("adminLogin", new AdminLogin());
        return "Login";  // Resolves to src/main/resources/templates/Login.html
    }
}
