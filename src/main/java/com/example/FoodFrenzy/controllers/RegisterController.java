package com.example.FoodFrenzy.controllers;

import com.example.FoodFrenzy.entities.User;
import com.example.FoodFrenzy.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;

@Controller
public class RegisterController {

    private final UserServices userServices;

    @Autowired
    public RegisterController(UserServices userServices) {
        this.userServices = userServices;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userRegistration", new User());
        return "register"; // register.html in templates
    }

    @PostMapping("/register")
    public String handleRegistration(
            @Valid @ModelAttribute("userRegistration") User userRegistration,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            // Spring will display field-specific error messages
            return "register";
        }
        if (userServices.emailExists(userRegistration.getUemail())) {
            model.addAttribute("registerError", "This email is already registered.");
            return "register";
        }
        userServices.addUser(userRegistration);
        model.addAttribute("registerSuccess", "Registration successful! You may now log in.");
        return "redirect:/login";
    }
}
