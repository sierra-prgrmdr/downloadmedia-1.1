package com.sena.downloadmedia.service;

import com.sena.downloadmedia.entity.Archivo;
import java.util.List;

public interface ArchivoService {
    List<Archivo> listarTodos();
    Archivo buscarPorId(Long id);
    Archivo guardar(Archivo archivo);
    Archivo actualizar(Long id, Archivo archivo);
    void eliminar(Long id);
    List<Archivo> listarPorClienteDirecto(Long clienteDirectoId);
}
