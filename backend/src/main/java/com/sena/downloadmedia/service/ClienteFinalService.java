package com.sena.downloadmedia.service;

import com.sena.downloadmedia.entity.ClienteFinal;
import java.util.List;

public interface ClienteFinalService {
    List<ClienteFinal> listarTodos();
    ClienteFinal buscarPorId(Long id);
    ClienteFinal guardar(ClienteFinal clienteFinal);
    ClienteFinal actualizar(Long id, ClienteFinal clienteFinal);
    void eliminar(Long id);
    List<ClienteFinal> listarPorClienteDirecto(Long clienteDirectoId);
}
