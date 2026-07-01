package com.carteleracliente.desktop_client.domain;


import java.time.LocalDate;
import java.util.List;

public record ClienteVista(
        Long id,
        String nombre,
        String apellido,
        String email,
        String telefono,
        LocalDate fechaRegistro,
        List<DireccionVista> direcciones
) {
    public String nombreCompleto() {
        return nombre + " " + apellido;
    }
}