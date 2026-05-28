package com.universidad.coursecatalog.infrastructure.persistence.adapter;

import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.domain.repository.CursoRepository;
import com.universidad.coursecatalog.infrastructure.persistence.entity.CursoEntity;
import com.universidad.coursecatalog.infrastructure.persistence.mapper.CursoMapper;
import com.universidad.coursecatalog.infrastructure.persistence.repository.JpaCursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * ADAPTER: implementa CursoRepository usando JPA.
 *
 * El dominio depende de la interfaz CursoRepository (abstracción).
 * Este adapter es la implementación concreta — vive en infraestructura.
 */
@Component
@RequiredArgsConstructor
public class CursoRepositoryAdapter implements CursoRepository {

    private final JpaCursoRepository jpaRepository;
    private final CursoMapper mapper;

    @Override
    public Curso save(Curso curso) {
        CursoEntity entity = mapper.toEntity(curso);
        CursoEntity saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Curso> findByCodigo(String codigo) {
        return jpaRepository.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public Optional<Curso> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Curso> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Curso> findByEstadoActivo() {
        return jpaRepository.findByEstadoActivo().stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return jpaRepository.existsByCodigo(codigo);
    }
}
