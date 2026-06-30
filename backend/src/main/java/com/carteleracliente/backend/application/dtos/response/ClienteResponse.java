package com.carteleracliente.backend.application.dtos.response;

import java.time.LocalDate;
import java.util.List;

public record ClienteResponse(
        Long id,
        String nombre,
        String apellido,
        String email,
        String telefono,
        LocalDate fechaRegistro,
        List<DireccionResponse> direcciones
) {}