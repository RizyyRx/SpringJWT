package com.example.demo.SpringJWT.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {

	public String loadUserByUsername(String username);
}
