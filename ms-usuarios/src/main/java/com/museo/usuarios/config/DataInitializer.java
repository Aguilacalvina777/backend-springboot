package com.museo.usuarios.config;

import com.museo.usuarios.model.UsuarioEntity;
import com.museo.usuarios.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;

    public DataInitializer(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepo.count() == 0) {
            usuarioRepo.saveAll(List.of(
                new UsuarioEntity("Carlos Mendoza (Admin)", "admin@museo.org", "admin123", "avatar1", "ADMINISTRADOR", "+56 9 8765 4321", "Chile", "Santiago", "Av. Libertador Bernardo O'Higgins 651"),
                new UsuarioEntity("Dra. Elena Rostova", "investigador@museo.org", "inves123", "avatar2", "INVESTIGADOR", "+34 612 345 678", "España", "Madrid", "Paseo del Prado s/n"),
                new UsuarioEntity("María Fernanda López", "maria@email.com", "cliente123", "avatar3", "CLIENTE", "+56 9 4567 8910", "Chile", "Santiago", "Av. Providencia 1234, Depto 402")
            ));
        }
    }
}
