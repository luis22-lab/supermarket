package com.supermarket.customers.security.policy;

import com.supermarket.customers.domain.entity.User;
import com.supermarket.customers.domain.entity.UserBean;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Component;
import java.time.Duration;
import java.time.Instant;

@Component
public class CustomerLoginPolicy implements LoginPolicy{

    @Override
    public void assertCanLogin(User user) {
        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new DisabledException("Usuario inactivo");
        }
        if (Boolean.TRUE.equals(user.getLocked()) && user.getLockUntil() != null
                && user.getLockUntil().isAfter(Instant.now())) {
            throw new LockedException("Cuenta bloqueada temporalmente");
        }
        if (Boolean.TRUE.equals(user.getMustChangePassword())) {
            throw new CredentialsExpiredException("Debe cambiar contraseña");
        }
    }

}
