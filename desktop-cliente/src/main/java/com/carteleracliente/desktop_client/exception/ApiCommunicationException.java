package com.carteleracliente.desktop_client.exception;

public class ApiCommunicationException extends RuntimeException {
    public ApiCommunicationException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
