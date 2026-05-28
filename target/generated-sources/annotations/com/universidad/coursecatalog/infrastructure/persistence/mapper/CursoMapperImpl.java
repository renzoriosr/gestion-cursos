package com.universidad.coursecatalog.infrastructure.persistence.mapper;

import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.infrastructure.persistence.entity.CursoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-27T19:47:08-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.3 (Oracle Corporation)"
)
@Component
public class CursoMapperImpl implements CursoMapper {

    @Override
    public CursoEntity toEntity(Curso curso) {
        if ( curso == null ) {
            return null;
        }

        CursoEntity.CursoEntityBuilder cursoEntity = CursoEntity.builder();

        cursoEntity.id( curso.getId() );
        cursoEntity.nombre( curso.getNombre() );
        cursoEntity.creditos( curso.getCreditos() );
        cursoEntity.cupoMaximo( curso.getCupoMaximo() );
        cursoEntity.vacantesDisponibles( curso.getVacantesDisponibles() );

        cursoEntity.codigo( curso.getCodigoStr() );
        cursoEntity.estado( curso.getEstado().name() );
        cursoEntity.codigosPrerrequisitos( curso.getCodigosPrerrequisitosStr() );

        return cursoEntity.build();
    }
}
