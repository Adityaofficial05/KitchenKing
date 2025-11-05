package com.example.FoodFrenzy.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FoodFrenzy.entities.Admin;
import com.example.FoodFrenzy.repositories.AdminRepository;

@Service
public class AdminServices {

    private final AdminRepository adminRepository;

    @Autowired
    public AdminServices(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<Admin> getAll() {
        return (List<Admin>) adminRepository.findAll();
    }

    public Optional<Admin> getAdmin(int id) {
        return adminRepository.findById(id);
    }

    public Admin update(Admin admin, int id) {
        // Update only if admin with given id exists
        Optional<Admin> existingAdmin = adminRepository.findById(id);
        if (existingAdmin.isPresent()) {
            admin.setAdminId(id); // Ensure id is set
            return adminRepository.save(admin);
        } else {
            throw new IllegalArgumentException("Admin with id " + id + " does not exist");
        }
    }

    public void delete(int id) {
        adminRepository.deleteById(id);
    }

    public Admin addAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public boolean validateAdminCredentials(String email, String password) {
        Admin admin = adminRepository.findByAdminEmail(email);
        return admin != null && admin.getAdminPassword().equals(password);
    }
}
