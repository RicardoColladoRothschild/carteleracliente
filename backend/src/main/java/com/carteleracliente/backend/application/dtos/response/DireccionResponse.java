package com.carteleracliente.backend.application.dtos.response;

public record DireccionResponse(
        Long id,
        String calle,
        String ciudad,
        String provincia,
        String codigoPostal,
        String pais,
        boolean principal
) {}