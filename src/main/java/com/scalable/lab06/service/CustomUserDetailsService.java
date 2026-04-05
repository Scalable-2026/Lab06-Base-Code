package com.scalable.lab06.service;

import com.scalable.lab06.model.User;
import com.scalable.lab06.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // TODO: Implement loadUserByUsername(String email)
    // 1. Find user by email using userRepository.findByEmail(email)
    //    - If not found, throw new UsernameNotFoundException("User not found with email: " + email)
    // 2. Return new org.springframework.security.core.userdetails.User(
    //        user.getEmail(),
    //        user.getPassword(),
    //        List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
    //    )

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        throw new UnsupportedOperationException("TODO: Implement this method");
    }
}
