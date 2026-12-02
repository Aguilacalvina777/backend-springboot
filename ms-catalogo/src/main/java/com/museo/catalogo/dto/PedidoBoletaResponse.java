package com.museo.catalogo.dto;

import com.museo.catalogo.model.BoletaEntity;
import com.museo.catalogo.model.SolicitudEntity;

public record PedidoBoletaResponse(SolicitudEntity solicitud, BoletaEntity boleta) {}
