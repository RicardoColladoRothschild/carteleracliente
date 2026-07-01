package com.carteleracliente.backend.infrastructure.adapter.out.persistence;

import com.carteleracliente.backend.exceptions.ClienteNotFoundException;
import com.carteleracliente.backend.application.port.out.ClienteRepositoryPort;
import com.carteleracliente.backend.domain.Cliente;
import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.ClienteJpaEntity;
import com.carteleracliente.backend.infrastructure.adapter.out.persistence.entity.DireccionJpaEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Component
public class ClienteRepositoryAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository clienteJpaRepository;
    private final ClienteEntityMapper mapper;

    public ClienteRepositoryAdapter(ClienteJpaRepository clienteJpaRepository, ClienteEntityMapper mapper) {
        this.clienteJpaRepository = clienteJpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public Cliente guardar(Cliente cliente) {
        ClienteJpaEntity entity = cliente.getId() != null
                ? clienteJpaRepository.findById(cliente.getId())
                .orElseThrow(() -> new ClienteNotFoundException(cliente.getId()))
                : new ClienteJpaEntity(cliente.getNombre(), cliente.getApellido(),
                cliente.getEmail(), cliente.getTelefono(), cliente.getFechaRegistro());

        entity.setNombre(cliente.getNombre());
        entity.setApellido(cliente.getApellido());
        entity.setEmail(cliente.getEmail());
        entity.setTelefono(cliente.getTelefono());

        entity.getDirecciones().clear();
        for (var direccion : cliente.getDirecciones()) {
            DireccionJpaEntity direccionEntity = mapper.toEntity(direccion);
            entity.addDireccion(direccionEntity);
        }

        ClienteJpaEntity guardado = clienteJpaRepository.save(entity);
        return mapper.toDomain(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteJpaRepository.findByIdWithDirecciones(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return clienteJpaRepository.findAllWithDirecciones().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void eliminarPorId(Long id) {
        clienteJpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorId(Long id) {
        return clienteJpaRepository.existsById(id);
    }
}