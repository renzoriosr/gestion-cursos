package com.universidad.coursecatalog.infrastructure.persistence.adapter;

import com.universidad.coursecatalog.domain.model.PeriodoAcademico;
import com.universidad.coursecatalog.domain.repository.PeriodoAcademicoRepository;
import com.universidad.coursecatalog.infrastructure.persistence.entity.PeriodoAcademicoEntity;
import com.universidad.coursecatalog.infrastructure.persistence.mapper.PeriodoMapper;
import com.universidad.coursecatalog.infrastructure.persistence.repository.JpaPeriodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PeriodoRepositoryAdapter implements PeriodoAcademicoRepository {

    private final JpaPeriodoRepository jpaRepository;
    private final PeriodoMapper mapper;

    @Override
    public PeriodoAcademico save(PeriodoAcademico periodo) {
        PeriodoAcademicoEntity entity = mapper.toEntity(periodo);
        PeriodoAcademicoEntity saved  = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
