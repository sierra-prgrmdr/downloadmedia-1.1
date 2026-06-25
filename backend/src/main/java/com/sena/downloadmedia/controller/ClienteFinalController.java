package com.sena.downloadmedia.controller;

import com.sena.downloadmedia.entity.ClienteFinal;
import com.sena.downloadmedia.service.ClienteFinalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clientes-finales")
@CrossOrigin(origins = "*")
public class ClienteFinalController {

    private final ClienteFinalService service;

    public ClienteFinalController(ClienteFinalService service) {
        this.service = service;
    }

    @GetMapping
    public List<ClienteFinal> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteFinal> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ClienteFinal> guardar(@RequestBody ClienteFinal c) {
        return ResponseEntity.ok(service.guardar(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteFinal> actualizar(@PathVariable Long id, @RequestBody ClienteFinal c) {
        return ResponseEntity.ok(service.actualizar(id, c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
