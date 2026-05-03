package com.supermarket.customers.domain.usecase;

import com.supermarket.customers.domain.entity.User;

public interface AuthenticateSuccessUseCase {
    void onSuccess(String user);
}
