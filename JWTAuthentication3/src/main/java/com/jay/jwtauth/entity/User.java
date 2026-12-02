package com.jay.jwtauth.entity;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User implements UserDetails{

	@Id
	public Long id;
	public String username;
	@Enumerated(EnumType.STRING)
	public Role role;
	public String password;
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(Long id, String username, Role role, String password) {
		super();
		this.id = id;
		this.username = username;
		this.role = role;
		this.password = password;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {


		Set<SimpleGrantedAuthority> authorities = new HashSet<>();

		authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));

		Set<SimpleGrantedAuthority> permissionsAuthorities = role.getPermissions().stream()
				.map(permissions->new SimpleGrantedAuthority(permissions.name()))
				.collect(Collectors.toSet());

		authorities.addAll(permissionsAuthorities);

		return authorities;

	}
	
	
}
