package com.jay.basicauth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jay.basicauth.repo.UserRepo;

@Service
public class AuthService implements UserDetailsService{

	
    private final UserRepo userRepo;

    public AuthService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		return userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException(username));
	}

}
