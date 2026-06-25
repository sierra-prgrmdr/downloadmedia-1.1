package com.sena.downloadmedia.controller;

import com.sena.downloadmedia.entity.ClienteDirecto;
import com.sena.downloadmedia.service.ClienteDirectoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes-directos")
@CrossOrigin(origins = "*")
public class ClienteDirectoController {

    private final ClienteDirectoService service;

    public ClienteDirectoController(ClienteDirectoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClienteDirecto> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDirecto> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ClienteDirecto> guardar(@RequestBody ClienteDirecto c) {
        return ResponseEntity.ok(service.guardar(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDirecto> actualizar(@PathVariable Long id, @RequestBody ClienteDirecto c) {
        return ResponseEntity.ok(service.actualizar(id, c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
