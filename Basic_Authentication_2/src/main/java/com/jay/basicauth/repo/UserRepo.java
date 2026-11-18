package com.jay.basicauth.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jay.basicauth.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String name);
}
