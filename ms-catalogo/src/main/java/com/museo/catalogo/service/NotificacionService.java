package com.museo.catalogo.service;

import com.museo.catalogo.model.NotificacionEntity;
import com.museo.catalogo.repository.NotificacionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NotificacionService {

    private final NotificacionRepository repo;

    public NotificacionService(NotificacionRepository repo) {
        this.repo = repo;
    }

    public List<NotificacionEntity> listarParaUsuario(Long userId) {
        return repo.findByUserIdOrUserIdOrderByIdDesc(0L, userId);
    }

    public NotificacionEntity crear(NotificacionEntity notif) {
        notif.setId(null);
        return repo.save(notif);
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notificación no encontrada");
        }
        repo.deleteById(id);
    }
}
