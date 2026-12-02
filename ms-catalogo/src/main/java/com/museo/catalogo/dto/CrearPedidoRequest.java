package com.museo.catalogo.dto;

public record CrearPedidoRequest(
    Long userId,
    String userName,
    String userEmail,
    String direccionEnvio,
    String paisDestino,
    String tipoEnvio,
    String metodoPago,
    String itemsResumen,
    double subtotal,
    double costoEnvio
) {}
