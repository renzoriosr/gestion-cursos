package com.universidad.coursecatalog.infrastructure.persistence.mapper;

import com.universidad.coursecatalog.domain.model.EstadoPeriodo;
import com.universidad.coursecatalog.domain.model.PeriodoAcademico;
import com.universidad.coursecatalog.infrastructure.persistence.entity.PeriodoAcademicoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PeriodoMapper {

    @Mapping(target = "estado", expression = "java(periodo.getEstado().name())")
    PeriodoAcademicoEntity toEntity(PeriodoAcademico periodo);

    default PeriodoAcademico toDomain(PeriodoAcademicoEntity e) {
        if (e == null) return null;
        return new PeriodoAcademico(
            e.getId(),
            e.getCodigo(),
            e.getFechaInicio(),
            e.getFechaFin(),
            e.getFechaInicioMatricula(),
            EstadoPeriodo.valueOf(e.getEstado())
        );
    }
}
