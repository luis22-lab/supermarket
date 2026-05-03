package com.supermarket.customers.domain.usecase;

import com.supermarket.customers.domain.enums.AuthenticateFailureReason;

public interface AuthenticateFailureUserUseCase {
    void onFailure(String userName, AuthenticateFailureReason reason);
}
