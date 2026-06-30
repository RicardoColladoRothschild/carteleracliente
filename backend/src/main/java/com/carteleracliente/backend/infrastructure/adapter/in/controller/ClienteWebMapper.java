package com.carteleracliente.backend.infrastructure.adapter.in.controller;

import com.carteleracliente.backend.application.dtos.request.ClienteRequest;
import com.carteleracliente.backend.application.dtos.request.DireccionRequest;
import com.carteleracliente.backend.application.dtos.response.ClienteResponse;
import com.carteleracliente.backend.application.dtos.response.DireccionResponse;
import com.carteleracliente.backend.domain.Cliente;
import com.carteleracliente.backend.domain.Direccion;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClienteWebMapper {

    public Cliente toDomain(ClienteRequest request) {
        Cliente cliente = Cliente.nuevo(request.nombre(), request.apellido(), request.email(), request.telefono());
        if (request.direcciones() != null) {
            request.direcciones().forEach(d -> cliente.agregarDireccion(toDomain(d)));
        }
        return cliente;
    }

    public Direccion toDomain(DireccionRequest request) {
        return new Direccion(request.id(), request.calle(), request.ciudad(),
                request.provincia(), request.codigoPostal(), request.pais(), request.principal());
    }

    public ClienteResponse toResponse(Cliente cliente) {
        List<DireccionResponse> direcciones = cliente.getDirecciones().stream()
                .map(this::toResponse)
                .toList();
        return new ClienteResponse(cliente.getId(), cliente.getNombre(), cliente.getApellido(),
                cliente.getEmail(), cliente.getTelefono(), cliente.getFechaRegistro(), direcciones);
    }

    public DireccionResponse toResponse(Direccion direccion) {
        return new DireccionResponse(direccion.getId(), direccion.getCalle(), direccion.getCiudad(),
                direccion.getProvincia(), direccion.getCodigoPostal(), direccion.getPais(), direccion.isPrincipal());
    }
}