package com.carteleracliente.backend.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public class Cliente {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private LocalDate fechaRegistro;
    private final List<Direccion> direcciones = new ArrayList<>();

    public Cliente(Long id, String nombre, String apellido, String email,
                   String telefono, LocalDate fechaRegistro, List<Direccion> direcciones) {
        this.id = id;
        this.nombre = requireNonBlank(nombre, "nombre");
        this.apellido = requireNonBlank(apellido, "apellido");
        this.email = requireValidEmail(email);
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro != null ? fechaRegistro : LocalDate.now();
        if (direcciones != null) {
            this.direcciones.addAll(direcciones);
        }
    }

    public static Cliente nuevo(String nombre, String apellido, String email, String telefono) {
        return new Cliente(null, nombre, apellido, email, telefono, LocalDate.now(), List.of());
    }

    private static String requireNonBlank(String value, String campo) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El campo '" + campo + "' del cliente no puede estar vacio");
        }
        return value;
    }

    private static String requireValidEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("El email '" + email + "' no tiene un formato valido");
        }
        return email;
    }

    public void agregarDireccion(Direccion direccion) {
        Objects.requireNonNull(direccion, "La direccion no puede ser nula");
        if (direccion.isPrincipal()) {
            this.direcciones.forEach(Direccion::desmarcarComoPrincipal);
        }
        this.direcciones.add(direccion);
    }

    public void eliminarDireccion(Long direccionId) {
        this.direcciones.removeIf(d -> Objects.equals(d.getId(), direccionId));
    }

    public void reemplazarDirecciones(List<Direccion> nuevas) {
        this.direcciones.clear();
        if (nuevas != null) {
            nuevas.forEach(this::agregarDireccionSinExclusividad);
        }
    }

    private void agregarDireccionSinExclusividad(Direccion direccion) {
        this.direcciones.add(direccion);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = requireNonBlank(nombre, "nombre");
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = requireNonBlank(apellido, "apellido");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = requireValidEmail(email);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public List<Direccion> getDirecciones() {
        return Collections.unmodifiableList(direcciones);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}