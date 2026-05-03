package com.supermarket.customers.presentacion.mapper;

import com.supermarket.customers.domain.entity.User;
import com.supermarket.customers.domain.entity.UserBean;
import com.supermarket.customers.presentacion.dto.RequestUserDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    RequestUserDto toDto(User u);


    @Mapping(target = "active", constant = "true")
    UserBean toUserBean(RequestUserDto u);
}
