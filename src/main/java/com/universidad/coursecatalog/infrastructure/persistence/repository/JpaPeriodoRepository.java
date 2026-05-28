package com.universidad.coursecatalog.infrastructure.persistence.repository;

import com.universidad.coursecatalog.infrastructure.persistence.entity.PeriodoAcademicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface JpaPeriodoRepository extends JpaRepository<PeriodoAcademicoEntity, Long> {
    Optional<PeriodoAcademicoEntity> findByCodigo(String codigo);
}
