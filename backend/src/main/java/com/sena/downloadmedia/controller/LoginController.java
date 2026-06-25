package com.sena.downloadmedia.controller;

import com.sena.downloadmedia.entity.ClienteDirecto;
import com.sena.downloadmedia.entity.ClienteFinal;
import com.sena.downloadmedia.repository.ClienteDirectoRepository;
import com.sena.downloadmedia.repository.ClienteFinalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "*")
public class LoginController {

    private final ClienteDirectoRepository clienteDirectoRepository;
    private final ClienteFinalRepository   clienteFinalRepository;

    public LoginController(ClienteDirectoRepository clienteDirectoRepository,
                           ClienteFinalRepository clienteFinalRepository) {
        this.clienteDirectoRepository = clienteDirectoRepository;
        this.clienteFinalRepository   = clienteFinalRepository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credenciales) {

        String username = credenciales.get("username");
        String password = credenciales.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body(error("Username y password son requeridos"));
        }

        // 1. Buscar en ClienteDirecto
        Optional<ClienteDirecto> clienteDirecto = clienteDirectoRepository.findByUsername(username);
        if (clienteDirecto.isPresent()) {
            if (clienteDirecto.get().getPassword().equals(password)) {
                Map<String, Object> respuesta = new HashMap<>();
                respuesta.put("mensaje", "Login exitoso");
                respuesta.put("rol",     "ADMIN");
                respuesta.put("id",      clienteDirecto.get().getId());
                respuesta.put("nombre",  clienteDirecto.get().getNombre());
                return ResponseEntity.ok(respuesta);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(error("Contraseña incorrecta"));
            }
        }

        // 2. Buscar en ClienteFinal
        Optional<ClienteFinal> clienteFinal = clienteFinalRepository.findByUsername(username);
        if (clienteFinal.isPresent()) {
            if (clienteFinal.get().getPassword().equals(password)) {
                Map<String, Object> respuesta = new HashMap<>();
                respuesta.put("mensaje", "Login exitoso");
                respuesta.put("rol",     "CLIENTE");
                respuesta.put("id",      clienteFinal.get().getId());
                respuesta.put("nombre",  clienteFinal.get().getNombre());
                return ResponseEntity.ok(respuesta);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(error("Contraseña incorrecta"));
            }
        }

        // 3. No encontrado en ninguna tabla
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(error("Usuario no encontrado"));
    }

    private Map<String, Object> error(String mensaje) {
        Map<String, Object> err = new HashMap<>();
        err.put("mensaje", mensaje);
        return err;
    }
}
