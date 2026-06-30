package com.carteleracliente.backend.application.port.in;


import com.carteleracliente.backend.domain.Cliente;

import java.util.List;

public interface ClienteUseCase {
    Cliente crear(Cliente cliente);
    Cliente obtener(Long id);
    List<Cliente> listarTodos();
    Cliente actualizar(Long id, Cliente datosActualizados);
    void eliminar(Long id);
}