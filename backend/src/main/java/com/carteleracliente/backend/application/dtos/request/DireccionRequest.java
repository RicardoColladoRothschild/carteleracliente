package com.carteleracliente.backend.application.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record DireccionRequest(
        Long id,
        @NotBlank String calle,
        @NotBlank String ciudad,
        @NotBlank String provincia,
        @NotBlank String codigoPostal,
        @NotBlank String pais,
        boolean principal
) {}