package com.example.FoodFrenzy.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.FoodFrenzy.entities.Admin;

@Repository
public interface AdminRepository extends CrudRepository<Admin, Integer> {

    /**
     * Find an Admin entity by email address.
     *
     * @param email the email of the admin
     * @return Admin entity if found, else null
     */
    Admin findByAdminEmail(String email);
}
