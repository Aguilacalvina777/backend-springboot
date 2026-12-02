package com.museo.usuarios.service;

import com.museo.usuarios.dto.UsuarioRequest;
import com.museo.usuarios.model.UsuarioEntity;
import com.museo.usuarios.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;

    public UsuarioService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    public UsuarioEntity login(String email, String password) {
        return usuarioRepo.findByEmailIgnoreCaseAndPassword(email.trim(), password.trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
    }

    public UsuarioEntity crear(UsuarioRequest req) {
        if (usuarioRepo.existsByEmailIgnoreCase(req.email().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya se encuentra registrado");
        }
        UsuarioEntity u = new UsuarioEntity(
                req.nombre().trim(),
                req.email().trim(),
                req.password(),
                req.avatarUri() != null ? req.avatarUri() : "avatar1",
                req.rol() != null && !req.rol().isBlank() ? req.rol() : "CLIENTE",
                req.telefono() != null ? req.telefono().trim() : "",
                req.pais() != null && !req.pais().isBlank() ? req.pais().trim() : "Chile",
                req.ciudad() != null && !req.ciudad().isBlank() ? req.ciudad().trim() : "Santiago",
                req.direccion() != null ? req.direccion().trim() : ""
        );
        return usuarioRepo.save(u);
    }

    public List<UsuarioEntity> listarTodos() {
        return usuarioRepo.findAll();
    }

    public UsuarioEntity obtenerPorId(Long id) {
        return usuarioRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public UsuarioEntity actualizar(Long id, UsuarioRequest req) {
        UsuarioEntity existente = obtenerPorId(id);
        if (usuarioRepo.existsByEmailIgnoreCaseAndIdNot(req.email().trim(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya pertenece a otra cuenta");
        }
        existente.setNombre(req.nombre().trim());
        existente.setEmail(req.email().trim());
        if (req.password() != null && !req.password().isBlank()) {
            existente.setPassword(req.password());
        }
        if (req.avatarUri() != null) existente.setAvatarUri(req.avatarUri());
        if (req.rol() != null && !req.rol().isBlank()) existente.setRol(req.rol());
        if (req.telefono() != null) existente.setTelefono(req.telefono().trim());
        if (req.pais() != null) existente.setPais(req.pais().trim());
        if (req.ciudad() != null) existente.setCiudad(req.ciudad().trim());
        if (req.direccion() != null) existente.setDireccion(req.direccion().trim());
        return usuarioRepo.save(existente);
    }

    public void eliminar(Long id) {
        if (!usuarioRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        usuarioRepo.deleteById(id);
    }
}
