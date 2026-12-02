package com.museo.catalogo.repository;

import com.museo.catalogo.model.MuseoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MuseoRepository extends JpaRepository<MuseoEntity, Long> {}
