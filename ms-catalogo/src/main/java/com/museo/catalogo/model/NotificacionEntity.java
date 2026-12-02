package com.museo.catalogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notificaciones")
public class NotificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String titulo;
    @Column(length = 800)
    private String descripcion;
    private String categoria;
    private String tiempoRelativo;
    private String pantallaDestino;
    private boolean leida = false;

    public NotificacionEntity() {}

    public NotificacionEntity(Long userId, String titulo, String descripcion, String categoria, String tiempoRelativo, String pantallaDestino) {
        this.userId = userId;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.tiempoRelativo = tiempoRelativo;
        this.pantallaDestino = pantallaDestino;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getTiempoRelativo() { return tiempoRelativo; }
    public void setTiempoRelativo(String tiempoRelativo) { this.tiempoRelativo = tiempoRelativo; }
    public String getPantallaDestino() { return pantallaDestino; }
    public void setPantallaDestino(String pantallaDestino) { this.pantallaDestino = pantallaDestino; }
    public boolean isLeida() { return leida; }
    public void setLeida(boolean leida) { this.leida = leida; }
}
