package com.museo.catalogo.service;

import com.museo.catalogo.dto.CrearPedidoRequest;
import com.museo.catalogo.dto.PedidoBoletaResponse;
import com.museo.catalogo.model.BoletaEntity;
import com.museo.catalogo.model.SolicitudEntity;
import com.museo.catalogo.repository.BoletaRepository;
import com.museo.catalogo.repository.SolicitudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PedidoBoletaService {

    private final SolicitudRepository solicitudRepo;
    private final BoletaRepository boletaRepo;

    public PedidoBoletaService(SolicitudRepository solicitudRepo, BoletaRepository boletaRepo) {
        this.solicitudRepo = solicitudRepo;
        this.boletaRepo = boletaRepo;
    }

    public List<SolicitudEntity> listarTodosPedidos() {
        return solicitudRepo.findAllByOrderByIdDesc();
    }

    public List<SolicitudEntity> listarPedidosPorUsuario(Long userId) {
        return solicitudRepo.findByUserIdOrderByIdDesc(userId);
    }

    public List<BoletaEntity> listarBoletas(Long userId) {
        return userId == null ? boletaRepo.findAllByOrderByIdDesc() : boletaRepo.findByUserIdOrderByIdDesc(userId);
    }

    @Transactional
    public PedidoBoletaResponse crearPedidoYBoleta(CrearPedidoRequest req) {
        int random = ThreadLocalRandom.current().nextInt(10000, 99999);
        String codigoOrden = "#2026-" + random;
        String folio = "BOL-2026-0" + random;
        String fechaCorta = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        double total = req.subtotal() + req.costoEnvio();
        double iva = Math.round((total * 0.19) * 100.0) / 100.0;

        SolicitudEntity sol = new SolicitudEntity();
        sol.setCodigoOrden(codigoOrden);
        sol.setUserId(req.userId());
        sol.setUserName(req.userName());
        sol.setFecha(fechaCorta);
        sol.setItemsResumen(req.itemsResumen());
        sol.setSubtotal(req.subtotal());
        sol.setCostoEnvio(req.costoEnvio());
        sol.setTotal(total);
        sol.setPaisDestino(req.paisDestino());
        sol.setTipoEnvio(req.tipoEnvio());
        sol.setEstado("Confirmado");
        sol.setDireccionEnvio(req.direccionEnvio());
        sol.setMetodoPago(req.metodoPago());
        sol.setBoletaFolio(folio);
        SolicitudEntity solGuardada = solicitudRepo.save(sol);

        BoletaEntity boleta = new BoletaEntity();
        boleta.setFolio(folio);
        boleta.setCodigoOrden(codigoOrden);
        boleta.setUserId(req.userId());
        boleta.setUserName(req.userName());
        boleta.setUserEmail(req.userEmail());
        boleta.setDireccionEnvio(req.direccionEnvio());
        boleta.setFechaHora(fechaHora);
        boleta.setMetodoPago(req.metodoPago());
        boleta.setItemsResumen(req.itemsResumen());
        boleta.setSubtotal(req.subtotal());
        boleta.setCostoEnvio(req.costoEnvio());
        boleta.setImpuestoIva(iva);
        boleta.setTotal(total);
        boleta.setEstadoPago("Pago Aprobado");
        BoletaEntity bolGuardada = boletaRepo.save(boleta);

        return new PedidoBoletaResponse(solGuardada, bolGuardada);
    }

    public SolicitudEntity actualizarEstado(Long id, String nuevoEstado) {
        SolicitudEntity sol = solicitudRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));
        sol.setEstado(nuevoEstado);
        return solicitudRepo.save(sol);
    }
}
