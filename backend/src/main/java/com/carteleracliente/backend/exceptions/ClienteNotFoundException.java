package com.carteleracliente.backend.exceptions;

public class ClienteNotFoundException extends RuntimeException {
    public ClienteNotFoundException(Long id) {
        super("No se encontro el cliente con id " + id);
    }
}
