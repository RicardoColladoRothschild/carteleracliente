package com.carteleracliente.desktop_client.application.port.out;

import com.carteleracliente.desktop_client.domain.ClienteVista;

import java.util.List;

public interface ClienteApiPort {
    List<ClienteVista> listarTodos();
    ClienteVista obtener(Long id);
    ClienteVista crear(ClienteVista cliente);
    ClienteVista actualizar(Long id, ClienteVista cliente);
    void eliminar(Long id);
}