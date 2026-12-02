package com.museo.catalogo.controller;

import com.museo.catalogo.model.CatalogoItemEntity;
import com.museo.catalogo.service.CatalogoItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalogo")
public class CatalogoItemController {

    private final CatalogoItemService service;

    public CatalogoItemController(CatalogoItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<CatalogoItemEntity> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CatalogoItemEntity> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<CatalogoItemEntity> crear(@RequestBody CatalogoItemEntity item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CatalogoItemEntity> actualizar(@PathVariable Long id, @RequestBody CatalogoItemEntity item) {
        return ResponseEntity.ok(service.actualizar(id, item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
