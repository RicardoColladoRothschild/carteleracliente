package com.carteleracliente.backend.infrastructure.adapter.in.controller;

import com.carteleracliente.backend.application.dtos.request.ClienteRequest;
import com.carteleracliente.backend.application.dtos.response.ClienteResponse;
import com.carteleracliente.backend.application.port.in.ClienteUseCase;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private static final Logger log = LoggerFactory.getLogger(ClienteController.class);

    private final ClienteUseCase clienteUseCase;
    private final ClienteWebMapper mapper;

    public ClienteController(ClienteUseCase clienteUseCase, ClienteWebMapper mapper) {
        this.clienteUseCase = clienteUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    public List<ClienteResponse> listar() {
        log.info("[Cartelera Cliente | Controller] - GET /api/clientes");
        return clienteUseCase.listarTodos().stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ClienteResponse obtener(@PathVariable Long id) {
        log.info("[Cartelera Cliente | Controller] - - GET /api/clientes/{}", id);
        return mapper.toResponse(clienteUseCase.obtener(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponse crear(@Valid @RequestBody ClienteRequest request) {
        log.info("[Cartelera Cliente | Controller] - - POST /api/clientes - email={}", request.email());
        return mapper.toResponse(clienteUseCase.crear(mapper.toDomain(request)));
    }

    @PutMapping("/{id}")
    public ClienteResponse actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequest request) {
        log.info("[Cartelera Cliente | Controller] - - PUT /api/clientes/{}", id);
        return mapper.toResponse(clienteUseCase.actualizar(id, mapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        log.info("[Cartelera Cliente | Controller] - - DELETE /api/clientes/{}", id);
        clienteUseCase.eliminar(id);
    }
}