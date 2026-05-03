package com.clean.supermarket.customers.infrastructure.mapper;

import com.clean.supermarket.customers.domain.entity.Client;
import com.clean.supermarket.customers.infrastructure.entity.ClientEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientInfraMapper {
    ClientEntity toEntity(Client c);
    Client toBean(ClientEntity c);

}
