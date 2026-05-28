package com.universidad.coursecatalog.domain.repository;

import com.universidad.coursecatalog.domain.model.Curso;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY INTERFACE — dominio puro, sin JPA
 *
 * El dominio define QUÉ necesita persistir.
 * La infraestructura define CÓMO lo persiste.
 */
public interface CursoRepository {
    Curso save(Curso curso);
    Optional<Curso> findByCodigo(String codigo);
    Optional<Curso> findById(Long id);
    List<Curso> findAll();
    List<Curso> findByEstadoActivo();
    boolean existsByCodigo(String codigo);
}
