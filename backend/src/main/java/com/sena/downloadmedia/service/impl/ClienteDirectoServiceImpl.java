package com.sena.downloadmedia.service.impl;

import com.sena.downloadmedia.entity.ClienteDirecto;
import com.sena.downloadmedia.exception.RecursoNoEncontradoException;
import com.sena.downloadmedia.exception.RegistroDuplicadoException;
import com.sena.downloadmedia.repository.ClienteDirectoRepository;
import com.sena.downloadmedia.service.ClienteDirectoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteDirectoServiceImpl implements ClienteDirectoService {

    private final ClienteDirectoRepository repository;

    public ClienteDirectoServiceImpl(ClienteDirectoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ClienteDirecto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public ClienteDirecto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente directo con id " + id + " no encontrado"));
    }

    @Override
    public ClienteDirecto guardar(ClienteDirecto c) {
        if (repository.existsByUsername(c.getUsername())) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente directo con el username: " + c.getUsername());
        }
        if (repository.existsByIdentificacion(c.getIdentificacion())) {
            throw new RegistroDuplicadoException(
                    "Ya existe un cliente directo con la identificación: " + c.getIdentificacion());
        }
        return repository.save(c);
    }

    @Override
    public ClienteDirecto actualizar(Long id, ClienteDirecto datos) {
        ClienteDirecto existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setTelefono(datos.getTelefono());
        existente.setCorreo(datos.getCorreo());
        existente.setIdentificacion(datos.getIdentificacion());
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(datos.getPassword());
        }
        return repository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException(
                    "Cliente directo con id " + id + " no encontrado");
        }
        repository.deleteById(id);
    }
}
