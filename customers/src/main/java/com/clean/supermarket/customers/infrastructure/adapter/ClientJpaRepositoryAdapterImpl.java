package com.clean.supermarket.customers.infrastructure.adapter;

import com.clean.supermarket.customers.domain.entity.Client;
import com.clean.supermarket.customers.domain.repository.ClientRepository;
import com.clean.supermarket.customers.infrastructure.mapper.ClientInfraMapper;
import com.clean.supermarket.customers.infrastructure.repository.ClientJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ClientJpaRepositoryAdapterImpl implements ClientRepository {

    private final ClientJpaRepository clientJpaRepository;
    private final ClientInfraMapper clientInfraMapper;

    @Override
    public Client create(Client c) {
        return clientInfraMapper.toBean(clientJpaRepository.save(clientInfraMapper.toEntity(c)));
    }
}
