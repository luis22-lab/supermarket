package com.supermarket.customers.domain.usecase;


import com.supermarket.customers.domain.entity.Client;
import com.supermarket.customers.domain.entity.User;

import java.util.Map;

public interface RegistrationNewClientUseCase {
   Map<Client,User> registerClientAndUser(Client c, User u);
}
