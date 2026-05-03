package com.supermarket.customers.domain.repository;

import com.supermarket.customers.domain.entity.User;

import java.util.Optional;

public interface UserRepository {
    User save(User u);
    Optional<User> findByUserName(String username);
    void registerFailedAttempt(String userName);
    void registerSuccessfulLogin(String userName);
}
