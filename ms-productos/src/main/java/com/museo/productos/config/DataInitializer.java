package com.museo.productos.config;

import com.museo.productos.model.ProductoEntity;
import com.museo.productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductoRepository repo;

    public DataInitializer(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.saveAll(List.of(
                new ProductoEntity("Curso de Curaduría Virtual", "Aprende a diseñar exhibiciones interactivas en 360° y gestión museográfica digital.", "Cursos", 49.0, 99, true, 4.9),
                new ProductoEntity("El Arte Colonial en Iberoamérica", "Libro de tapa dura ilustrado con más de 300 láminas a color de museos participantes.", "Libros", 35.0, 25, false, 4.8),
                new ProductoEntity("Kit de Restauración Básica", "Set de pinceles finos, lupa 10x, bisturí de precisión y guantes libres de ácido.", "Materiales", 120.0, 15, false, 4.7),
                new ProductoEntity("Taller de Fotogrametría Patrimonial", "Digitaliza piezas arqueológicas e históricas en modelos 3D con tu smartphone.", "Cursos", 65.0, 50, true, 4.9),
                new ProductoEntity("Catálogo Museo del Prado (Edición Especial)", "Revisión comentada de las 100 obras más influyentes del Prado.", "Libros", 55.0, 18, false, 4.9),
                new ProductoEntity("Guía Práctica de Conservación Preventiva", "Manual técnico para el manejo de humedad, luz y temperatura en colecciones.", "Libros", 28.0, 30, false, 4.6)
            ));
        }
    }
}
