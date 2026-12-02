package com.museo.catalogo.config;

import com.museo.catalogo.model.*;
import com.museo.catalogo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MuseoRepository museoRepo;
    private final CatalogoItemRepository catalogoRepo;
    private final SolicitudRepository solicitudRepo;
    private final BoletaRepository boletaRepo;
    private final NotificacionRepository notifRepo;

    public DataInitializer(
            MuseoRepository museoRepo,
            CatalogoItemRepository catalogoRepo,
            SolicitudRepository solicitudRepo,
            BoletaRepository boletaRepo,
            NotificacionRepository notifRepo
    ) {
        this.museoRepo = museoRepo;
        this.catalogoRepo = catalogoRepo;
        this.solicitudRepo = solicitudRepo;
        this.boletaRepo = boletaRepo;
        this.notifRepo = notifRepo;
    }

    @Override
    public void run(String... args) {
        if (museoRepo.count() == 0) {
            museoRepo.saveAll(List.of(
                new MuseoEntity("Museo Nacional de Arte Colonial", "Colombia", "Bogotá", "Alberga una rica colección de arte colonial, pinturas, esculturas y orfebrería del siglo XVII.", "Arte", 4.8, 128, "https://museocolonial.gov.co/", 4.5955, -74.0754, true),
                new MuseoEntity("Museo de Arte Contemporáneo (MUAC)", "México", "Ciudad de México", "Exhibiciones de arte contemporáneo, instalaciones multimedia y archivo documental.", "Arte", 4.7, 215, "https://muac.unam.mx/", 19.3182, -99.1886, true),
                new MuseoEntity("Museo Nacional del Prado", "España", "Madrid", "Una de las pinacotecas más importantes del mundo con obras maestras europeas.", "Historia", 4.9, 540, "https://www.museodelprado.es/", 40.4138, -3.6921, true),
                new MuseoEntity("Museo Larco", "Perú", "Lima", "Arte precolombino en una mansión virreinal rodeada de jardines históricos.", "Arqueología", 4.9, 320, "https://www.museolarco.org/", -12.0722, -77.0706, true),
                new MuseoEntity("Museo Nacional de Bellas Artes", "Chile", "Santiago", "Principal centro de difusión de artes visuales chilenas y sudamericanas.", "Arte", 4.6, 190, "https://www.mnba.gob.cl/", -33.4357, -70.6436, true),
                new MuseoEntity("Museo de Arte Latinoamericano (MALBA)", "Argentina", "Buenos Aires", "Obras emblemáticas del arte moderno y contemporáneo latinoamericano.", "Arte", 4.8, 280, "https://www.malba.org.ar/", -34.5768, -58.4034, true)
            ));
        }

        if (catalogoRepo.count() == 0) {
            catalogoRepo.saveAll(List.of(
                new CatalogoItemEntity("Colección Virreinal Andina", "Archivo digitalizado de pintura cuzqueña y quiteña.", "Colección", 1L, "Colombia", true),
                new CatalogoItemEntity("Archivo Multimedia MUAC", "Registro histórico de arte contemporáneo mexicano.", "Archivo", 2L, "México", true),
                new CatalogoItemEntity("Tesoros Precolombinos", "Catálogo fotogramétrico de cerámica Mochica.", "Exposición", 4L, "Perú", true)
            ));
        }

        if (solicitudRepo.count() == 0) {
            SolicitudEntity s1 = new SolicitudEntity();
            s1.setCodigoOrden("#2026-00123");
            s1.setUserId(3L);
            s1.setUserName("María Fernanda López");
            s1.setFecha("15 Mar 2026");
            s1.setItemsResumen("1x Curso de Curaduría Virtual");
            s1.setSubtotal(49.0);
            s1.setCostoEnvio(0.0);
            s1.setTotal(49.0);
            s1.setPaisDestino("Chile");
            s1.setTipoEnvio("Digital Inmediato");
            s1.setEstado("Entregado");
            s1.setDireccionEnvio("Av. Providencia 1234, Depto 402");
            s1.setMetodoPago("Tarjeta de Crédito");
            s1.setBoletaFolio("BOL-2026-000123");
            solicitudRepo.save(s1);

            BoletaEntity b1 = new BoletaEntity();
            b1.setFolio("BOL-2026-000123");
            b1.setCodigoOrden("#2026-00123");
            b1.setUserId(3L);
            b1.setUserName("María Fernanda López");
            b1.setUserEmail("maria@email.com");
            b1.setDireccionEnvio("Av. Providencia 1234, Depto 402");
            b1.setFechaHora("15/03/2026 14:22");
            b1.setMetodoPago("Tarjeta de Crédito");
            b1.setItemsResumen("1x Curso de Curaduría Virtual");
            b1.setSubtotal(49.0);
            b1.setCostoEnvio(0.0);
            b1.setImpuestoIva(9.31);
            b1.setTotal(49.0);
            b1.setEstadoPago("Pago Aprobado");
            boletaRepo.save(b1);
        }

        if (notifRepo.count() == 0) {
            notifRepo.saveAll(List.of(
                new NotificacionEntity(0L, "Nueva exposición virtual", "El Museo del Prado inauguró su sala inmersiva 360°.", "Exhibiciones", "Hace 2 h", "MAPA"),
                new NotificacionEntity(3L, "Boleta electrónica emitida", "Tu pago para la orden #2026-00123 fue aprobado.", "Envíos", "Hace 1 d", "SOLICITUDES")
            ));
        }
    }
}
