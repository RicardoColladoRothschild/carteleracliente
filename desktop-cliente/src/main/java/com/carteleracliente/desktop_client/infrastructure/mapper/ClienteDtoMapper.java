package com.carteleracliente.desktop_client.infrastructure.mapper;

import com.carteleracliente.desktop_client.application.port.dto.ClienteDto;
import com.carteleracliente.desktop_client.application.port.dto.DireccionDto;
import com.carteleracliente.desktop_client.domain.ClienteVista;
import com.carteleracliente.desktop_client.domain.DireccionVista;

import java.util.List;

public class ClienteDtoMapper {

    public ClienteVista toDomain(ClienteDto dto) {
        List<DireccionVista> direcciones = dto.direcciones() == null ? List.of() :
                dto.direcciones()   .stream().map(this::toDomain).toList();
        return new ClienteVista(dto.id(), dto.nombre(), dto.apellido(), dto.email(),
                dto.telefono(), dto.fechaRegistro(), direcciones);
    }

    public DireccionVista toDomain(DireccionDto json) {
        return new DireccionVista(json.id(), json.calle(), json.ciudad(), json.provincia(),
                json.codigoPostal(), json.pais(), json.principal());
    }

    public ClienteDto toJson(ClienteVista vista) {
        List<DireccionDto> direcciones = vista.direcciones().stream().map(this::toJson).toList();
        return new ClienteDto(vista.id(), vista.nombre(), vista.apellido(), vista.email(),
                vista.telefono(), vista.fechaRegistro(), direcciones);
    }

    public DireccionDto toJson(DireccionVista vista) {
        return new DireccionDto(vista.id(), vista.calle(), vista.ciudad(), vista.provincia(),
                vista.codigoPostal(), vista.pais(), vista.principal());
    }
}