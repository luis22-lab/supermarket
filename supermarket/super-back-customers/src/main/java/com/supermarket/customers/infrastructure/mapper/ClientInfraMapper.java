package com.supermarket.customers.infrastructure.mapper;

import com.supermarket.customers.domain.entity.Client;
import com.supermarket.customers.domain.entity.ClientBean;
import com.supermarket.customers.infrastructure.entity.ClientEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientInfraMapper {
    ClientEntity toEntity(Client c);
    ClientBean toBean(ClientEntity c);

}
