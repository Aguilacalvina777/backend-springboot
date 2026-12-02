package com.museo.catalogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "solicitudes")
public class SolicitudEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoOrden;
    private Long userId;
    private String userName;
    private String fecha;
    @Column(length = 1000)
    private String itemsResumen;
    private double subtotal;
    private double costoEnvio;
    private double total;
    private String paisDestino;
    private String tipoEnvio;
    private String estado;
    private String direccionEnvio;
    private String metodoPago;
    private String boletaFolio;

    public SolicitudEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoOrden() { return codigoOrden; }
    public void setCodigoOrden(String codigoOrden) { this.codigoOrden = codigoOrden; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getItemsResumen() { return itemsResumen; }
    public void setItemsResumen(String itemsResumen) { this.itemsResumen = itemsResumen; }
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    public double getCostoEnvio() { return costoEnvio; }
    public void setCostoEnvio(double costoEnvio) { this.costoEnvio = costoEnvio; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getPaisDestino() { return paisDestino; }
    public void setPaisDestino(String paisDestino) { this.paisDestino = paisDestino; }
    public String getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(String tipoEnvio) { this.tipoEnvio = tipoEnvio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public String getBoletaFolio() { return boletaFolio; }
    public void setBoletaFolio(String boletaFolio) { this.boletaFolio = boletaFolio; }
}
