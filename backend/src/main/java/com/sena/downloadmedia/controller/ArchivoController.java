package com.sena.downloadmedia.controller;

import com.sena.downloadmedia.entity.Archivo;
import com.sena.downloadmedia.service.ArchivoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/archivos")
@CrossOrigin(origins = "*")
public class ArchivoController {

    private final ArchivoService service;

    public ArchivoController(ArchivoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Archivo> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public ResponseEntity<Archivo> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/cliente/{clienteDirectoId}")
    public List<Archivo> listarPorCliente(@PathVariable Long clienteDirectoId) {
        return service.listarPorClienteDirecto(clienteDirectoId);
    }

    @PostMapping
    public ResponseEntity<Archivo> guardar(@RequestBody Archivo a) {
        return ResponseEntity.ok(service.guardar(a));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Archivo> actualizar(@PathVariable Long id, @RequestBody Archivo a) {
        return ResponseEntity.ok(service.actualizar(id, a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
