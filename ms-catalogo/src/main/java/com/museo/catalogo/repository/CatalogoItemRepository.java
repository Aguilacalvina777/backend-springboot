package com.museo.catalogo.repository;

import com.museo.catalogo.model.CatalogoItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogoItemRepository extends JpaRepository<CatalogoItemEntity, Long> {}
