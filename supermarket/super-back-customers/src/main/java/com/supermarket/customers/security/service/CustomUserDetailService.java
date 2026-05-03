package com.supermarket.customers.security.service;

import com.supermarket.customers.domain.repository.UserRepository;
import com.supermarket.customers.security.policy.LoginPolicy;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;
    private final LoginPolicy loginPolicy;
    @Override
    public UserDetails loadUserByUsername(String username) {
        var user = userRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        loginPolicy.assertCanLogin(user);
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserName())
                .password(user.getPassword())
                .roles(user.getRol())
                .build();
    }
}