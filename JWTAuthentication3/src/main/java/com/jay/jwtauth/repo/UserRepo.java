package com.jay.jwtauth.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jay.jwtauth.entity.User;


public interface UserRepo extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String name);
}
