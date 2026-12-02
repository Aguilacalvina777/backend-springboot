package com.museo.catalogo.repository;

import com.museo.catalogo.model.SolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudEntity, Long> {
    List<SolicitudEntity> findByUserIdOrderByIdDesc(Long userId);
    List<SolicitudEntity> findAllByOrderByIdDesc();
}
