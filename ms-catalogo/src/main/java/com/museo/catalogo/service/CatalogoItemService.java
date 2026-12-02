package com.museo.catalogo.service;

import com.museo.catalogo.model.CatalogoItemEntity;
import com.museo.catalogo.repository.CatalogoItemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CatalogoItemService {

    private final CatalogoItemRepository repo;

    public CatalogoItemService(CatalogoItemRepository repo) {
        this.repo = repo;
    }

    public List<CatalogoItemEntity> listarTodos() {
        return repo.findAll();
    }

    public CatalogoItemEntity obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ítem de catálogo no encontrado"));
    }

    public CatalogoItemEntity crear(CatalogoItemEntity item) {
        item.setId(null);
        return repo.save(item);
    }

    public CatalogoItemEntity actualizar(Long id, CatalogoItemEntity actualizado) {
        CatalogoItemEntity existente = obtenerPorId(id);
        existente.setTitulo(actualizado.getTitulo());
        existente.setDescripcion(actualizado.getDescripcion());
        existente.setTipo(actualizado.getTipo());
        existente.setMuseoId(actualizado.getMuseoId());
        existente.setPaisOrigen(actualizado.getPaisOrigen());
        existente.setActivo(actualizado.isActivo());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ítem de catálogo no encontrado");
        }
        repo.deleteById(id);
    }
}
