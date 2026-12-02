package com.museo.productos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 1200)
    private String descripcion;

    private String categoria;
    private double precioUsd;
    private int stock;
    private boolean esCurso;
    private double rating = 4.5;

    public ProductoEntity() {}

    public ProductoEntity(String titulo, String descripcion, String categoria, double precioUsd, int stock, boolean esCurso, double rating) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precioUsd = precioUsd;
        this.stock = stock;
        this.esCurso = esCurso;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getPrecioUsd() { return precioUsd; }
    public void setPrecioUsd(double precioUsd) { this.precioUsd = precioUsd; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public boolean isEsCurso() { return esCurso; }
    public void setEsCurso(boolean esCurso) { this.esCurso = esCurso; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}
