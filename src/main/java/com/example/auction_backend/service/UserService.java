package com.example.auction_backend.service;

import com.example.auction_backend.model.User;
import com.example.auction_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch user from DB
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Return a Spring Security User object
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // This must be the encrypted password from DB
                .roles(user.getRole())         // e.g., "USER" or "ADMIN"
                .build();
    }

    public User getUser(Long id){
        java.util.Optional<User> user = userRepository.findById(id);
        return user.get();
    }

   public User getUserByUsername(String userName){
         return userRepository.findByUsername(userName).get();
    }

    @Transactional
    public String CreateUser(User user){
        if(userRepository.existsByUsername(user.getUsername())){
             return "User is already exists";
        }
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User Registered!!";
    }



}
