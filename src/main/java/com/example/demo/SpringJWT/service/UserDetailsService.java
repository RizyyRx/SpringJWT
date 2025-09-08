package com.example.demo.SpringJWT.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.SpringJWT.entity.User;
import com.example.demo.SpringJWT.repository.UserRepository;

@Service
public class UserDetailsService implements UserService{

	@Autowired
    private UserRepository userRepository;
 
    @Override
    public String loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
 
        return (user.getUsername());
    }
}
