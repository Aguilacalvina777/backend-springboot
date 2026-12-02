package com.museo.catalogo.repository;

import com.museo.catalogo.model.BoletaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoletaRepository extends JpaRepository<BoletaEntity, Long> {
    List<BoletaEntity> findByUserIdOrderByIdDesc(Long userId);
    List<BoletaEntity> findAllByOrderByIdDesc();
}
