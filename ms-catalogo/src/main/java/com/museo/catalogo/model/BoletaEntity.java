package com.museo.catalogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "boletas")
public class BoletaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String folio;
    private String codigoOrden;
    private Long userId;
    private String userName;
    private String userEmail;
    private String direccionEnvio;
    private String fechaHora;
    private String metodoPago;
    @Column(length = 1000)
    private String itemsResumen;
    private double subtotal;
    private double costoEnvio;
    private double impuestoIva;
    private double total;
    private String estadoPago = "Pago Aprobado";

    public BoletaEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
    public String getCodigoOrden() { return codigoOrden; }
    public void setCodigoOrden(String codigoOrden) { this.codigoOrden = codigoOrden; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public String getItemsResumen() { return itemsResumen; }
    public void setItemsResumen(String itemsResumen) { this.itemsResumen = itemsResumen; }
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    public double getCostoEnvio() { return costoEnvio; }
    public void setCostoEnvio(double costoEnvio) { this.costoEnvio = costoEnvio; }
    public double getImpuestoIva() { return impuestoIva; }
    public void setImpuestoIva(double impuestoIva) { this.impuestoIva = impuestoIva; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getEstadoPago() { return estadoPago; }
    public void setEstadoPago(String estadoPago) { this.estadoPago = estadoPago; }
}
