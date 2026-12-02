package com.museo.catalogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "catalogo_general")
public class CatalogoItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 1200)
    private String descripcion;

    private String tipo; // Colección, Exposición, Archivo
    private Long museoId;
    private String paisOrigen;
    private boolean activo = true;

    public CatalogoItemEntity() {}

    public CatalogoItemEntity(String titulo, String descripcion, String tipo, Long museoId, String paisOrigen, boolean activo) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.museoId = museoId;
        this.paisOrigen = paisOrigen;
        this.activo = activo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Long getMuseoId() { return museoId; }
    public void setMuseoId(Long museoId) { this.museoId = museoId; }
    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
