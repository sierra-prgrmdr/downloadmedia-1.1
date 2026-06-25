package com.sena.downloadmedia.service.impl;

import com.sena.downloadmedia.entity.ClienteFinal;
import com.sena.downloadmedia.exception.RecursoNoEncontradoException;
import com.sena.downloadmedia.exception.RegistroDuplicadoException;
import com.sena.downloadmedia.repository.ClienteDirectoRepository;
import com.sena.downloadmedia.repository.ClienteFinalRepository;
import com.sena.downloadmedia.service.ClienteFinalService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteFinalServiceImpl implements ClienteFinalService {

    private final ClienteFinalRepository   repository;
    private final ClienteDirectoRepository clienteDirectoRepository;

    public ClienteFinalServiceImpl(ClienteFinalRepository repository,
                                   ClienteDirectoRepository clienteDirectoRepository) {
        this.repository               = repository;
        this.clienteDirectoRepository = clienteDirectoRepository;
    }

    @Override
    public List<ClienteFinal> listarTodos() {
        return repository.findAll();
    }

    @Override
    public ClienteFinal buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente final con id " + id + " no encontrado"));
    }

    @Override
    public ClienteFinal guardar(ClienteFinal c) {
        if (repository.existsByUsername(c.getUsername())) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente final con el username: " + c.getUsername());
        }
        if (repository.existsByCodigo(c.getCodigo())) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente final con el código: " + c.getCodigo());
        }
        if (c.getClienteDirecto() == null || c.getClienteDirecto().getId() == null) {
            throw new RecursoNoEncontradoException("Debe indicar el cliente directo al que pertenece");
        }
        clienteDirectoRepository.findById(c.getClienteDirecto().getId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente directo con id " + c.getClienteDirecto().getId() + " no encontrado"));
        return repository.save(c);
    }

    @Override
    public ClienteFinal actualizar(Long id, ClienteFinal datos) {
        ClienteFinal existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setDireccion(datos.getDireccion());
        existente.setTelefono(datos.getTelefono());
        existente.setCorreo(datos.getCorreo());
        existente.setCodigo(datos.getCodigo());
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(datos.getPassword());
        }
        return repository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException(
                    "Cliente final con id " + id + " no encontrado");
        }
        repository.deleteById(id);
    }

    @Override
    public List<ClienteFinal> listarPorClienteDirecto(Long clienteDirectoId) {
        return repository.findByClienteDirectoId(clienteDirectoId);
    }
}
