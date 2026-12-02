package com.museo.productos.service;

import com.museo.productos.model.ProductoEntity;
import com.museo.productos.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<ProductoEntity> listarTodos() {
        return repo.findAll();
    }

    public ProductoEntity obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    public ProductoEntity crear(ProductoEntity producto) {
        producto.setId(null);
        return repo.save(producto);
    }

    public ProductoEntity actualizar(Long id, ProductoEntity actualizado) {
        ProductoEntity existente = obtenerPorId(id);
        existente.setTitulo(actualizado.getTitulo());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setCategoria(actualizado.getCategoria());
        existente.setPrecioUsd(actualizado.getPrecioUsd());
        existente.setStock(actualizado.getStock());
        existente.setEsCurso(actualizado.isEsCurso());
        existente.setRating(actualizado.getRating());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
        repo.deleteById(id);
    }
}
