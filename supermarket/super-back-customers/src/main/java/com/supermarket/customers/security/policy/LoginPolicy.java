package com.supermarket.customers.security.policy;

import com.supermarket.customers.domain.entity.User;

public interface LoginPolicy {
    void assertCanLogin(User user);
}
