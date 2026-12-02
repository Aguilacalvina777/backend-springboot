package com.museo.catalogo.controller;

import com.museo.catalogo.model.MuseoEntity;
import com.museo.catalogo.service.MuseoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/museos")
public class MuseoController {

    private final MuseoService service;

    public MuseoController(MuseoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MuseoEntity> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MuseoEntity> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<MuseoEntity> crear(@RequestBody MuseoEntity museo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(museo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MuseoEntity> actualizar(@PathVariable Long id, @RequestBody MuseoEntity actualizado) {
        return ResponseEntity.ok(service.actualizar(id, actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
