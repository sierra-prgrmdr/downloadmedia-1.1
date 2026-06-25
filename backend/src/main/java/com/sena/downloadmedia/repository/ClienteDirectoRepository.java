package com.sena.downloadmedia.repository;

import com.sena.downloadmedia.entity.ClienteDirecto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteDirectoRepository extends JpaRepository<ClienteDirecto, Long> {

    Optional<ClienteDirecto> findByUsername(String username);
    Optional<ClienteDirecto> findByIdentificacion(String identificacion);
    boolean existsByUsername(String username);
    boolean existsByIdentificacion(String identificacion);
}
