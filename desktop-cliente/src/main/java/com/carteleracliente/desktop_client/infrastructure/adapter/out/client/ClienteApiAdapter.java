package com.carteleracliente.desktop_client.infrastructure.adapter.out.client;



import com.carteleracliente.desktop_client.application.port.dto.ClienteDto;
import com.carteleracliente.desktop_client.application.port.out.ClienteApiPort;
import com.carteleracliente.desktop_client.exception.ApiCommunicationException;
import com.carteleracliente.desktop_client.infrastructure.mapper.ClienteDtoMapper;
import com.carteleracliente.desktop_client.domain.ClienteVista;
import com.carteleracliente.desktop_client.domain.DireccionVista;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

public class ClienteApiAdapter implements ClienteApiPort {

    private static final Logger log = LoggerFactory.getLogger(ClienteApiAdapter.class);

    private final RestClient restClient;
    private final ClienteDtoMapper mapper = new ClienteDtoMapper();

    public ClienteApiAdapter(String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
        log.info("[ ClienteApiAdapter ] - ClienteApiAdapter inicializado con baseUrl={}", baseUrl);
    }

    @Override
    public List<ClienteVista> listarTodos() {
        try {
            ClienteDto[] respuesta = restClient.get().retrieve().body(ClienteDto[].class);
            return respuesta == null ? List.of() : List.of(respuesta).stream().map(mapper::toDomain).toList();
        } catch (RestClientException ex) {
            log.error("[ ClienteApiAdapter ] - Error al listar clientes", ex);
            throw new ApiCommunicationException("No se pudo obtener la lista de clientes", ex);
        }
    }

    @Override
    public ClienteVista obtener(Long id) {
        try {
            ClienteDto respuesta = restClient.get().uri("/{id}", id).retrieve().body(ClienteDto.class);
            return mapper.toDomain(respuesta);
        } catch (RestClientException ex) {
            log.error("[ ClienteApiAdapter ] - Error al obtener cliente id={}", id, ex);
            throw new ApiCommunicationException("No se pudo obtener el cliente " + id, ex);
        }
    }

    @Override
    public ClienteVista crear(ClienteVista cliente) {
        try {
            ClienteDto respuesta = restClient.post()
                    .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                    .body(mapper.toJson(cliente))
                    .retrieve()
                    .body(ClienteDto.class);
            return mapper.toDomain(respuesta);
        } catch (RestClientException ex) {
            log.error("[ ClienteApiAdapter ] - Error al crear cliente", ex);
            throw new ApiCommunicationException("No se pudo crear el cliente", ex);
        }
    }

    @Override
    public ClienteVista actualizar(Long id, ClienteVista cliente) {
        try {
            ClienteDto respuesta = restClient.put()
                    .uri("/{id}", id)
                    .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                    .body(mapper.toJson(cliente))
                    .retrieve()
                    .body(ClienteDto.class);
            return mapper.toDomain(respuesta);
        } catch (RestClientException ex) {
            log.error("[ ClienteApiAdapter ] - Error al actualizar cliente id={}", id, ex);
            throw new ApiCommunicationException("No se pudo actualizar el cliente " + id, ex);
        }
    }

    @Override
    public void eliminar(Long id) {
        try {
            restClient.delete().uri("/{id}", id).retrieve().toBodilessEntity();
        } catch (RestClientException ex) {
            log.error("[ ClienteApiAdapter ] - Error al eliminar cliente id={}", id, ex);
            throw new ApiCommunicationException("No se pudo eliminar el cliente " + id, ex);
        }
    }
}