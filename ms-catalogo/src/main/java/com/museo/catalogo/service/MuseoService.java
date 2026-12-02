package com.museo.catalogo.service;

import com.museo.catalogo.model.MuseoEntity;
import com.museo.catalogo.repository.MuseoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MuseoService {

    private final MuseoRepository repo;

    public MuseoService(MuseoRepository repo) {
        this.repo = repo;
    }

    public List<MuseoEntity> listarTodos() {
        return repo.findAll();
    }

    public MuseoEntity obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Museo no encontrado"));
    }

    public MuseoEntity crear(MuseoEntity museo) {
        museo.setId(null);
        return repo.save(museo);
    }

    public MuseoEntity actualizar(Long id, MuseoEntity actualizado) {
        MuseoEntity existente = obtenerPorId(id);
        existente.setNombre(actualizado.getNombre());
        existente.setPais(actualizado.getPais());
        existente.setCiudad(actualizado.getCiudad());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setCategoria(actualizado.getCategoria());
        existente.setRating(actualizado.getRating());
        existente.setResenasCount(actualizado.getResenasCount());
        existente.setRecorridoVirtualUrl(actualizado.getRecorridoVirtualUrl());
        existente.setLatitud(actualizado.getLatitud());
        existente.setLongitud(actualizado.getLongitud());
        existente.setEstaPublicado(actualizado.isEstaPublicado());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Museo no encontrado");
        }
        repo.deleteById(id);
    }
}
