package com.clean.supermarket.customers.application.usecase;

import com.clean.supermarket.customers.domain.entity.Client;
import com.clean.supermarket.customers.domain.repository.ClientRepository;
import com.clean.supermarket.customers.domain.usecase.NewClientUseCase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class NewClientUseCaseImpl implements NewClientUseCase {

    private final ClientRepository clientRepository;

    public Client newClient(Client c) {
        final var created = clientRepository.create(c);
        return created;
    }
}
