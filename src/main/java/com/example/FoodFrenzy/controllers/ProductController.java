package com.example.FoodFrenzy.controllers;

import com.example.FoodFrenzy.entities.Product;
import com.example.FoodFrenzy.services.ProductServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class ProductController {

    private final ProductServices productServices;

    @Autowired
    public ProductController(ProductServices productServices) {
        this.productServices = productServices;
    }

    // Show the product addition form (optional)
    @GetMapping("/addProduct")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "Add_Product";
    }

    // Add a new product
    @PostMapping("/addingProduct")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            // Redisplay form with error messages
            return "Add_Product";
        }
        productServices.addProduct(product);
        return "redirect:/admin/services";
    }

    // Show update product form
    @GetMapping("/updateProduct/{productId}")
    public String showUpdateForm(@PathVariable("productId") int productId, Model model) {
        Product product = productServices.getProduct(productId);
        if (product == null) {
            // Handle product not found gracefully
            model.addAttribute("errorMessage", "Product not found");
            return "error";
        }
        model.addAttribute("product", product);
        return "Update_Product";
    }

    // Update product data
    @PostMapping("/updatingProduct/{productId}")
    public String updateProduct(@PathVariable("productId") int productId,
                                @Valid @ModelAttribute("product") Product product,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            return "Update_Product";
        }
        productServices.updateProduct(product, productId);
        return "redirect:/admin/services";
    }

    // Delete product
    @GetMapping("/deleteProduct/{productId}")
    public String deleteProduct(@PathVariable("productId") int productId, Model model) {
        productServices.deleteProduct(productId);
        return "redirect:/admin/services";
    }
}
