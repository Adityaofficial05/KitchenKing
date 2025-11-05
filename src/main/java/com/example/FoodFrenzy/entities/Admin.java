package com.example.FoodFrenzy.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "admin", uniqueConstraints = @UniqueConstraint(columnNames = "adminEmail"))
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int adminId;

    @NotBlank(message = "Admin name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Column(length = 50)
    private String adminName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Column(length = 100, unique = true)
    private String adminEmail;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(length = 255)
    private String adminPassword;

    @NotBlank(message = "Contact number is required")
    @Size(min = 10, max = 15, message = "Enter a valid contact number")
    @Column(length = 15)
    private String adminNumber;

    // Getters and Setters
    public int getAdminId() {
        return adminId;
    }
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }
    public String getAdminName() {
        return adminName;
    }
    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }
    public String getAdminEmail() {
        return adminEmail;
    }
    public void setAdminEmail(String adminEmail) {
        this.adminEmail = adminEmail;
    }
    public String getAdminPassword() {
        return adminPassword;
    }
    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }
    public String getAdminNumber() {
        return adminNumber;
    }
    public void setAdminNumber(String adminNumber) {
        this.adminNumber = adminNumber;
    }

    @Override
    public String toString() {
        return "Admin [adminId=" + adminId +
                ", adminName=" + adminName +
                ", adminEmail=" + adminEmail +
                ", adminNumber=" + adminNumber +
                "]";
    }
}
