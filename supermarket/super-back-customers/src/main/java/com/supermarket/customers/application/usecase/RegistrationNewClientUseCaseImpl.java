package com.supermarket.customers.application.usecase;

import com.supermarket.customers.domain.entity.Client;
import com.supermarket.customers.domain.entity.User;
import com.supermarket.customers.domain.entity.UserBean;
import com.supermarket.customers.domain.enums.CustomerRolEnum;
import com.supermarket.customers.domain.repository.ClientRepository;
import com.supermarket.customers.domain.repository.UserRepository;
import com.supermarket.customers.domain.usecase.RegistrationNewClientUseCase;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@AllArgsConstructor
public class RegistrationNewClientUseCaseImpl implements RegistrationNewClientUseCase {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Transactional
    public Map<Client, User> registerClientAndUser(Client c, User u) {
        UserBean userHigh = toHighUserBean(u);
        return Map.of(clientRepository.create(c),userRepository.save(userHigh));
    }
    private UserBean toHighUserBean(User u){
        if (!(u instanceof UserBean bean)) {
            throw new IllegalArgumentException("Se esperaba una instancia de UserBean");
        }
        bean.setPassword(encoder.encode(bean.getPassword()));
        bean.setLocked(false);
        bean.setActive(true);
        bean.setFailedAttemps(0);
        bean.setMustChangePassword(false);
        bean.setRol(CustomerRolEnum.ROL_USER.toString());
        return bean;
    }
}
