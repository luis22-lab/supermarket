package com.supermarket.customers.infrastructure.mapper;

import com.supermarket.customers.domain.entity.User;
import com.supermarket.customers.domain.entity.UserBean;
import com.supermarket.customers.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserInfraMapper {

    UserBean toBean(UserEntity u);
    UserEntity toEntity(User u);
}
