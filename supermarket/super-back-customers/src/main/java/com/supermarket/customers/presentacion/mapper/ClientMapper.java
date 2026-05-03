package com.supermarket.customers.presentacion.mapper;

import com.supermarket.customers.domain.entity.ClientBean;
import com.supermarket.customers.presentacion.dto.RequestClientDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientBean toClientBean(RequestClientDto reqClient);
}
