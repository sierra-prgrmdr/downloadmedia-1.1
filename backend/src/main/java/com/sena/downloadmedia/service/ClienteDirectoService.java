package com.sena.downloadmedia.service;

import com.sena.downloadmedia.entity.ClienteDirecto;
import java.util.List;

public interface ClienteDirectoService {
    List<ClienteDirecto> listarTodos();
    ClienteDirecto buscarPorId(Long id);
    ClienteDirecto guardar(ClienteDirecto clienteDirecto);
    ClienteDirecto actualizar(Long id, ClienteDirecto clienteDirecto);
    void eliminar(Long id);
}
