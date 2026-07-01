package com.carteleracliente.desktop_client.domain;


public record DireccionVista(
        Long id,
        String calle,
        String ciudad,
        String provincia,
        String codigoPostal,
        String pais,
        boolean principal
) {}