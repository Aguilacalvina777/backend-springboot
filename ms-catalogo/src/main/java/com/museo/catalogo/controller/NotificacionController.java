package com.museo.catalogo.controller;

import com.museo.catalogo.model.NotificacionEntity;
import com.museo.catalogo.service.NotificacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<NotificacionEntity> listar(@RequestParam(defaultValue = "0") Long userId) {
        return service.listarParaUsuario(userId);
    }

    @PostMapping
    public ResponseEntity<NotificacionEntity> crear(@RequestBody NotificacionEntity notif) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(notif));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
