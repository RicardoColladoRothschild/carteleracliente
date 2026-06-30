package com.carteleracliente.backend.application.port.out;


import com.carteleracliente.backend.domain.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {
    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long id);
    List<Cliente> listarTodos();
    void eliminarPorId(Long id);
    boolean existePorId(Long id);
}