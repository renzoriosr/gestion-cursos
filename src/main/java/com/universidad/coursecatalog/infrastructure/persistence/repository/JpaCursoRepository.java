package com.universidad.coursecatalog.infrastructure.persistence.repository;

import com.universidad.coursecatalog.infrastructure.persistence.entity.CursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface JpaCursoRepository extends JpaRepository<CursoEntity, Long> {
    Optional<CursoEntity> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);

    @Query("SELECT c FROM CursoEntity c WHERE c.estado = 'ACTIVO'")
    List<CursoEntity> findByEstadoActivo();
}
