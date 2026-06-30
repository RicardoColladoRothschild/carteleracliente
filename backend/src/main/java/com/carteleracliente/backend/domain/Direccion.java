package com.carteleracliente.backend.domain;

import lombok.Data;

import java.util.Objects;


@Data
public class Direccion {

    private Long id;
    private String calle;
    private String ciudad;
    private String provincia;
    private String codigoPostal;
    private String pais;
    private boolean principal;

    public Direccion(Long id, String calle, String ciudad, String provincia,
                     String codigoPostal, String pais, boolean principal) {
        this.id = id;
        this.calle = requireNonBlank(calle, "calle");
        this.ciudad = requireNonBlank(ciudad, "ciudad");
        this.provincia = requireNonBlank(provincia, "provincia");
        this.codigoPostal = requireNonBlank(codigoPostal, "codigoPostal");
        this.pais = requireNonBlank(pais, "pais");
        this.principal = principal;
    }

    public static Direccion nueva(String calle, String ciudad, String provincia,
                                  String codigoPostal, String pais, boolean principal) {
        return new Direccion(null, calle, ciudad, provincia, codigoPostal, pais, principal);
    }

    private static String requireNonBlank(String value, String campo) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El campo '" + campo + "' de la direccion no puede estar vacio");
        }
        return value;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Direccion direccion)) return false;
        return Objects.equals(id, direccion.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}