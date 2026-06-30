package com.carteleracliente.backend.infrastructure.adapter.out.persistence;

import com.carteleracliente.backend.domain.Cliente;
import com.carteleracliente.backend.domain.Direccion;
import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.ClienteJpaEntity;
import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.DireccionJpaEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClienteEntityMapper {

    public Cliente toDomain(ClienteJpaEntity entity) {
        List<Direccion> direcciones = entity.getDirecciones().stream()
                .map(this::toDomain)
                .toList();
        return new Cliente(entity.getId(), entity.getNombre(), entity.getApellido(),
                entity.getEmail(), entity.getTelefono(), entity.getFechaRegistro(), direcciones);
    }

    public Direccion toDomain(DireccionJpaEntity entity) {
        return new Direccion(entity.getId(), entity.getCalle(), entity.getCiudad(),
                entity.getProvincia(), entity.getCodigoPostal(), entity.getPais(), entity.isPrincipal());
    }

    public DireccionJpaEntity toEntity(Direccion direccion) {
        return new DireccionJpaEntity(direccion.getId(), direccion.getCalle(), direccion.getCiudad(),
                direccion.getProvincia(), direccion.getCodigoPostal(), direccion.getPais(), direccion.isPrincipal());
    }
}