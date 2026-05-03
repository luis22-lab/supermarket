package com.supermarket.customers.application.usecase;

import com.supermarket.customers.domain.enums.AuthenticateFailureReason;
import com.supermarket.customers.domain.repository.UserRepository;
import com.supermarket.customers.domain.usecase.AuthenticateFailureUserUseCase;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthenticateFailureUseCaseImpl implements AuthenticateFailureUserUseCase {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public void onFailure(String userName, AuthenticateFailureReason reason) {
        if(userName == null || userName.isBlank()){
            return;
        }
        switch (reason){
            case BAD_CREDENTIALS ->
                userRepository.registerFailedAttempt(userName);
        }
    }
}
