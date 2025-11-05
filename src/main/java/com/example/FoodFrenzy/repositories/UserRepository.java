package com.example.FoodFrenzy.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.FoodFrenzy.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Custom finder to get User by email address
    User findUserByUemail(String email);
}
