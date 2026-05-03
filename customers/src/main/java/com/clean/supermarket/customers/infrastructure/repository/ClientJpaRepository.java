package com.clean.supermarket.customers.infrastructure.repository;

import com.clean.supermarket.customers.infrastructure.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientEntity,Integer> {
}
