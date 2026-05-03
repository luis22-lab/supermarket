package com.supermarket.customers.infrastructure.repository;

import com.supermarket.customers.infrastructure.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpaRepository extends JpaRepository<ClientEntity,Long> {
}
