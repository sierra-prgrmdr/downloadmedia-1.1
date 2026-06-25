package com.sena.downloadmedia.repository;

import com.sena.downloadmedia.entity.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ArchivoRepository extends JpaRepository<Archivo, Long> {

    List<Archivo> findByClienteDirectoId(Long clienteDirectoId);
    List<Archivo> findByTipo(String tipo);
    List<Archivo> findByCalidad(String calidad);
}
