package com.carteleracliente.backend.infrastructure.adapter.out.persistence;

import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, Long> {
}