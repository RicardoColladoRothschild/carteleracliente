package com.carteleracliente.desktop_client.application.port.dto;

import java.time.LocalDate;
import java.util.List;

public record ClienteDto(
        Long id,
        String nombre,
        String apellido,
        String email,
        String telefono,
        LocalDate fechaRegistro,
        List<DireccionDto> direcciones
) {}
