package com.sena.downloadmedia.service.impl;

import com.sena.downloadmedia.entity.Archivo;
import com.sena.downloadmedia.exception.RecursoNoEncontradoException;
import com.sena.downloadmedia.repository.ArchivoRepository;
import com.sena.downloadmedia.repository.ClienteDirectoRepository;
import com.sena.downloadmedia.service.ArchivoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArchivoServiceImpl implements ArchivoService {

    private final ArchivoRepository        repository;
    private final ClienteDirectoRepository clienteDirectoRepository;

    public ArchivoServiceImpl(ArchivoRepository repository,
                              ClienteDirectoRepository clienteDirectoRepository) {
        this.repository               = repository;
        this.clienteDirectoRepository = clienteDirectoRepository;
    }

    @Override
    public List<Archivo> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Archivo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Archivo con id " + id + " no encontrado"));
    }

    @Override
    public Archivo guardar(Archivo a) {
        if (a.getClienteDirecto() == null || a.getClienteDirecto().getId() == null) {
            throw new RecursoNoEncontradoException("Debe indicar el cliente directo que genera el archivo");
        }
        clienteDirectoRepository.findById(a.getClienteDirecto().getId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cliente directo con id " + a.getClienteDirecto().getId() + " no encontrado"));
        return repository.save(a);
    }

    @Override
    public Archivo actualizar(Long id, Archivo datos) {
        Archivo existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setTipo(datos.getTipo());
        existente.setCalidad(datos.getCalidad());
        existente.setFecha(datos.getFecha());
        existente.setUrl(datos.getUrl());
        return repository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException(
                    "Archivo con id " + id + " no encontrado");
        }
        repository.deleteById(id);
    }

    @Override
    public List<Archivo> listarPorClienteDirecto(Long clienteDirectoId) {
        return repository.findByClienteDirectoId(clienteDirectoId);
    }
}
