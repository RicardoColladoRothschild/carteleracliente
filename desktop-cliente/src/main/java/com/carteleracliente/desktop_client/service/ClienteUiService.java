package com.carteleracliente.desktop_client.service;

import com.carteleracliente.desktop_client.application.port.out.ClienteApiPort;
import com.carteleracliente.desktop_client.domain.ClienteVista;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class ClienteUiService {

    private static final Logger log = LoggerFactory.getLogger(ClienteUiService.class);

    private final ClienteApiPort clienteApiPort;

    public ClienteUiService(ClienteApiPort clienteApiPort) {
        this.clienteApiPort = clienteApiPort;
    }

    public List<ClienteVista> listar() {
        log.info("[ClienteUiService ] - Solicitando listado de clientes");
        return clienteApiPort.listarTodos();
    }

    public ClienteVista obtener(Long id) {
        log.info("[ClienteUiService ] - Solicitando cliente id={}", id);
        return clienteApiPort.obtener(id);
    }

    public ClienteVista crear(ClienteVista cliente) {
        log.info("[ClienteUiService ] - Creando cliente email={}", cliente.email());
        return clienteApiPort.crear(cliente);
    }

    public ClienteVista actualizar(Long id, ClienteVista cliente) {
        log.info("[ClienteUiService ] - Actualizando cliente id={}", id);
        return clienteApiPort.actualizar(id, cliente);
    }

    public void eliminar(Long id) {
        log.info("[ClienteUiService ] - Eliminando cliente id={}", id);
        clienteApiPort.eliminar(id);
    }
}
