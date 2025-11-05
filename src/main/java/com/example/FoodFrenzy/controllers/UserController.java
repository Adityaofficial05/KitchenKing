package com.example.FoodFrenzy.controllers;

import com.example.FoodFrenzy.entities.User;
import com.example.FoodFrenzy.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/admin") // Add a root mapping if all actions are admin-related
public class UserController {

    private final UserServices services;

    @Autowired
    public UserController(UserServices services) {
        this.services = services;
    }

    // Display form for adding a user (optional but improves UX)
    @GetMapping("/addUser")
    public String showAddUserForm(Model model) {
        model.addAttribute("user", new User());
        return "Add_User";
    }

    // Add user
    @PostMapping("/addingUser")
    public String addUser(@Valid @ModelAttribute("user") User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            // Handle validation errors
            return "Add_User";
        }
        services.addUser(user);
        return "redirect:/admin/services";
    }

    // Display form for updating user
    @GetMapping("/updateUser/{id}")
    public String showUpdateUserForm(@PathVariable("id") int id, Model model) {
        Optional<User> optionalUser = services.getUser(id);
        if (optionalUser.isEmpty()) {
            model.addAttribute("error", "User not found!");
            return "error"; // or redirect to an appropriate page
        }
        model.addAttribute("user", optionalUser.get());
        return "Update_User";
    }

    @PostMapping("/updatingUser/{id}")
    public String updateUser(@PathVariable("id") int id,
                             @Valid @ModelAttribute("user") User user,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "Update_User";
        }
        services.updateUser(user, id);
        return "redirect:/admin/services";
    }


    // Delete user
    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable("id") int id) {
        services.deleteUser(id);
        return "redirect:/admin/services";
    }
}
