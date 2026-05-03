package com.supermarket.customers.application.usecase;

import com.supermarket.customers.domain.repository.UserRepository;
import com.supermarket.customers.domain.usecase.AuthenticateSuccessUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class AuthenticateSuccessUseCaseImpl implements AuthenticateSuccessUseCase {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public void onSuccess(String userName) {
        if (userName == null || userName.isBlank()) {
            return;
        }
        userRepository.registerSuccessfulLogin(userName);
    }
}
