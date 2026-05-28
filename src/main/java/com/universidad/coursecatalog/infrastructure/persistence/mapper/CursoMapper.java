package com.universidad.coursecatalog.infrastructure.persistence.mapper;

import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.domain.model.EstadoCurso;
import com.universidad.coursecatalog.infrastructure.persistence.entity.CursoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * MAPPER: Curso (dominio) ↔ CursoEntity (JPA)
 *
 * MapStruct genera la implementación en tiempo de compilación.
 * componentModel = "spring" → el mapper es un bean de Spring.
 */
@Mapper(componentModel = "spring")
public interface CursoMapper {

    @Mapping(target = "codigo",               expression = "java(curso.getCodigoStr())")
    @Mapping(target = "estado",               expression = "java(curso.getEstado().name())")
    @Mapping(target = "codigosPrerrequisitos",expression = "java(curso.getCodigosPrerrequisitosStr())")
    CursoEntity toEntity(Curso curso);

    /**
     * toDomain() usa default method porque Curso no tiene setters públicos.
     */
    default Curso toDomain(CursoEntity e) {
        if (e == null) return null;
        return new Curso(
            e.getId(),
            e.getCodigo(),
            e.getNombre(),
            e.getCreditos(),
            e.getCupoMaximo(),
            e.getVacantesDisponibles(),
            EstadoCurso.valueOf(e.getEstado()),
            e.getCodigosPrerrequisitos()
        );
    }
}
