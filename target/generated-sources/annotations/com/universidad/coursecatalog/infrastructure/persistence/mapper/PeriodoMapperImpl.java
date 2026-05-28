package com.universidad.coursecatalog.infrastructure.persistence.mapper;

import com.universidad.coursecatalog.domain.model.PeriodoAcademico;
import com.universidad.coursecatalog.infrastructure.persistence.entity.PeriodoAcademicoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-27T19:47:08-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.3 (Oracle Corporation)"
)
@Component
public class PeriodoMapperImpl implements PeriodoMapper {

    @Override
    public PeriodoAcademicoEntity toEntity(PeriodoAcademico periodo) {
        if ( periodo == null ) {
            return null;
        }

        PeriodoAcademicoEntity.PeriodoAcademicoEntityBuilder periodoAcademicoEntity = PeriodoAcademicoEntity.builder();

        periodoAcademicoEntity.id( periodo.getId() );
        periodoAcademicoEntity.codigo( periodo.getCodigo() );
        periodoAcademicoEntity.fechaInicio( periodo.getFechaInicio() );
        periodoAcademicoEntity.fechaFin( periodo.getFechaFin() );
        periodoAcademicoEntity.fechaInicioMatricula( periodo.getFechaInicioMatricula() );

        periodoAcademicoEntity.estado( periodo.getEstado().name() );

        return periodoAcademicoEntity.build();
    }
}
