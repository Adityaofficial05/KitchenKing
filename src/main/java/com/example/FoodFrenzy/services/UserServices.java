package com.example.FoodFrenzy.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FoodFrenzy.entities.User;
import com.example.FoodFrenzy.repositories.UserRepository;

@Service
public class UserServices {

    private final UserRepository userRepository;

    @Autowired
    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public Optional<User> getUser(int id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return Optional.ofNullable(userRepository.findUserByUemail(email));
    }

    public User updateUser(User user, int id) {
        return userRepository.findById(id).map(existingUser -> {
            user.setU_id(id);
            return userRepository.save(user);
        }).orElseThrow(() -> new IllegalArgumentException("User with id " + id + " does not exist"));
    }

    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    // More efficient and simpler login validation
    public boolean validateLoginCredentials(String email, String password) {
        return getUserByEmail(email)
                .map(user -> user.getUpassword().equals(password))
                .orElse(false);
    }

    // Correct implementation to check if email exists
    public boolean emailExists(String uemail) {
        return getUserByEmail(uemail).isPresent();
    }
}
