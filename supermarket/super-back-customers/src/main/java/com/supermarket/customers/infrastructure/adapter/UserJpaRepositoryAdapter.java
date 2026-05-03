package com.supermarket.customers.infrastructure.adapter;

import com.supermarket.customers.domain.entity.User;
import com.supermarket.customers.domain.repository.UserRepository;
import com.supermarket.customers.infrastructure.mapper.UserInfraMapper;
import com.supermarket.customers.infrastructure.repository.UserJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@Component
@AllArgsConstructor
public class UserJpaRepositoryAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserInfraMapper userInfraMapper;

    public User save(User u) {
        return userInfraMapper.toBean(userJpaRepository.save(userInfraMapper.toEntity(u)));
    }

    public Optional<User> findByUserName(String username) {
        return userJpaRepository.findByUserName(username).map(userInfraMapper::toBean);
    }

    @Override
    public void registerFailedAttempt(String userName) {
        userJpaRepository.incrementFailedAttempts(userName);
        userJpaRepository.lockIfThresholdReached(userName,5,Instant.now().plus(Duration.ofMinutes(5)));
    }

    @Override
    public void registerSuccessfulLogin(String userName) {
        userJpaRepository.resetSecurityStateOnSuccess(userName, Instant.now());
    }


}
