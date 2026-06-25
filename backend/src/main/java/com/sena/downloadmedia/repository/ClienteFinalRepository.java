package com.sena.downloadmedia.repository;

import com.sena.downloadmedia.entity.ClienteFinal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClienteFinalRepository extends JpaRepository<ClienteFinal, Long> {

    Optional<ClienteFinal> findByUsername(String username);
    Optional<ClienteFinal> findByCodigo(String codigo);
    List<ClienteFinal> findByClienteDirectoId(Long clienteDirectoId);
    boolean existsByUsername(String username);
    boolean existsByCodigo(String codigo);
}
