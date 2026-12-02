package com.museo.catalogo.controller;

import com.museo.catalogo.dto.CrearPedidoRequest;
import com.museo.catalogo.dto.EstadoRequest;
import com.museo.catalogo.dto.PedidoBoletaResponse;
import com.museo.catalogo.model.BoletaEntity;
import com.museo.catalogo.model.SolicitudEntity;
import com.museo.catalogo.service.PedidoBoletaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PedidoBoletaController {

    private final PedidoBoletaService service;

    public PedidoBoletaController(PedidoBoletaService service) {
        this.service = service;
    }

    @GetMapping("/pedidos")
    public List<SolicitudEntity> listarTodosPedidos() {
        return service.listarTodosPedidos();
    }

    @GetMapping("/pedidos/usuario/{userId}")
    public List<SolicitudEntity> listarPedidosPorUsuario(@PathVariable Long userId) {
        return service.listarPedidosPorUsuario(userId);
    }

    @PostMapping("/pedidos")
    public ResponseEntity<PedidoBoletaResponse> crearPedido(@RequestBody CrearPedidoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearPedidoYBoleta(req));
    }

    @PutMapping("/pedidos/{id}/estado")
    public ResponseEntity<SolicitudEntity> actualizarEstado(@PathVariable Long id, @RequestBody EstadoRequest req) {
        return ResponseEntity.ok(service.actualizarEstado(id, req.estado()));
    }

    @GetMapping("/boletas")
    public List<BoletaEntity> listarBoletas(@RequestParam(required = false) Long userId) {
        return service.listarBoletas(userId);
    }

    @GetMapping("/boletas/usuario/{userId}")
    public List<BoletaEntity> listarBoletasUsuario(@PathVariable Long userId) {
        return service.listarBoletas(userId);
    }
}
