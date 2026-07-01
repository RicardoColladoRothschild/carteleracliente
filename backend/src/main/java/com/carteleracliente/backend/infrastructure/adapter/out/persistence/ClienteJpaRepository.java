package com.carteleracliente.backend.infrastructure.adapter.out.persistence;

import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, Long> {


    @Query("select distinct c from ClienteJpaEntity c left join fetch c.direcciones where c.id = :id")
    Optional<ClienteJpaEntity> findByIdWithDirecciones(Long id);

    @Query("select distinct c from ClienteJpaEntity c left join fetch c.direcciones")
    List<ClienteJpaEntity> findAllWithDirecciones();
}