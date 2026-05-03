package com.clean.supermarket.customers.presentacion.mapper;

import com.clean.supermarket.customers.domain.entity.ClientBean;
import com.clean.supermarket.customers.presentacion.dto.RequestClientDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientBean toClientBean(RequestClientDto reqClient);
}
