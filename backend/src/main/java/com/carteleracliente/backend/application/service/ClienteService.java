package com.carteleracliente.backend.application.service;


import com.carteleracliente.backend.application.port.in.ClienteUseCase;
import com.carteleracliente.backend.application.port.out.ClienteRepositoryPort;
import com.carteleracliente.backend.domain.Cliente;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.carteleracliente.backend.exceptions.ClienteNotFoundException;

import java.util.List;

@Service
public class ClienteService implements ClienteUseCase {

    private static final Logger log = LoggerFactory.getLogger(ClienteService.class);

    private final ClienteRepositoryPort clienteRepositoryPort;

    public ClienteService(ClienteRepositoryPort clienteRepositoryPort) {
        this.clienteRepositoryPort = clienteRepositoryPort;
    }

    @Override
    public Cliente crear(Cliente cliente) {
        log.info("Creando cliente con email={}", cliente.getEmail());
        Cliente guardado = clienteRepositoryPort.guardar(cliente);
        log.info("Cliente creado con id={}", guardado.getId());
        return guardado;
    }

    @Override
    public Cliente obtener(Long id) {
        log.debug("Buscando cliente id={}", id);
        return clienteRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> {
                    log.warn("Cliente id={} no encontrado", id);
                    return new ClienteNotFoundException(id);
                });
    }

    @Override
    public List<Cliente> listarTodos() {
        log.debug("Listando todos los clientes");
        return clienteRepositoryPort.listarTodos();
    }

    @Override
    public Cliente actualizar(Long id, Cliente datosActualizados) {
        log.info("Actualizando cliente id={}", id);
        Cliente existente = obtener(id);
        existente.setNombre(datosActualizados.getNombre());
        existente.setApellido(datosActualizados.getApellido());
        existente.setEmail(datosActualizados.getEmail());
        existente.setTelefono(datosActualizados.getTelefono());
        existente.reemplazarDirecciones(datosActualizados.getDirecciones());
        Cliente guardado = clienteRepositoryPort.guardar(existente);
        log.info("Cliente id={} actualizado", id);
        return guardado;
    }

    @Override
    public void eliminar(Long id) {
        log.info("Eliminando cliente id={}", id);
        if (!clienteRepositoryPort.existePorId(id)) {
            throw new ClienteNotFoundException(id);
        }
        clienteRepositoryPort.eliminarPorId(id);
        log.info("Cliente id={} eliminado", id);
    }
}
