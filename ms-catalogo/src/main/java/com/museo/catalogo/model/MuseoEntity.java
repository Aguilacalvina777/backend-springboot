package com.museo.catalogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "museos")
public class MuseoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String pais;

    @Column(nullable = false)
    private String ciudad;

    @Column(length = 1200)
    private String descripcion;

    private String categoria;
    private double rating = 4.5;
    private int resenasCount = 10;
    private String recorridoVirtualUrl = "";
    private double latitud;
    private double longitud;
    private boolean estaPublicado = true;

    public MuseoEntity() {}

    public MuseoEntity(String nombre, String pais, String ciudad, String descripcion, String categoria,
                       double rating, int resenasCount, String recorridoVirtualUrl,
                       double latitud, double longitud, boolean estaPublicado) {
        this.nombre = nombre;
        this.pais = pais;
        this.ciudad = ciudad;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.rating = rating;
        this.resenasCount = resenasCount;
        this.recorridoVirtualUrl = recorridoVirtualUrl;
        this.latitud = latitud;
        this.longitud = longitud;
        this.estaPublicado = estaPublicado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public int getResenasCount() { return resenasCount; }
    public void setResenasCount(int resenasCount) { this.resenasCount = resenasCount; }
    public String getRecorridoVirtualUrl() { return recorridoVirtualUrl; }
    public void setRecorridoVirtualUrl(String recorridoVirtualUrl) { this.recorridoVirtualUrl = recorridoVirtualUrl; }
    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }
    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }
    public boolean isEstaPublicado() { return estaPublicado; }
    public void setEstaPublicado(boolean estaPublicado) { this.estaPublicado = estaPublicado; }
}
