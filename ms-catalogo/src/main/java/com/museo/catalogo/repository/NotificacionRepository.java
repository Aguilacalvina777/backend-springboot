package com.museo.catalogo.repository;

import com.museo.catalogo.model.NotificacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificacionRepository extends JpaRepository<NotificacionEntity, Long> {
    List<NotificacionEntity> findByUserIdOrUserIdOrderByIdDesc(Long zero, Long userId);
}
