package com.carteleracliente.desktop_client.application.port.dto;

public record DireccionDto(
        Long id,
        String calle,
        String ciudad,
        String provincia,
        String codigoPostal,
        String pais,
        boolean principal
) {}