package com.universidad.coursecatalog.application.usecase;

import com.universidad.coursecatalog.application.dto.AbrirPeriodoCommand;
import com.universidad.coursecatalog.application.dto.PeriodoResponse;
import com.universidad.coursecatalog.domain.model.PeriodoAcademico;
import com.universidad.coursecatalog.domain.repository.PeriodoAcademicoRepository;
import lombok.RequiredArgsConstructor;

/**
 * USE CASE: Abrir Periodo Académico
 *
 * Evento de dominio: InscripcionesAbiertas
 *
 * Al crear el periodo, las inscripciones quedan automáticamente abiertas
 * (estado = MATRICULA_ABIERTA, con 15 días de ventana antes del inicio).
 */
@RequiredArgsConstructor
public class AbrirPeriodoUseCase {

    private final PeriodoAcademicoRepository periodoRepository;

    public PeriodoResponse execute(AbrirPeriodoCommand cmd) {

        PeriodoAcademico periodo = new PeriodoAcademico(
            cmd.getCodigo(),
            cmd.getFechaInicio()
        );

        PeriodoAcademico guardado = periodoRepository.save(periodo);
        System.out.println("[EVENTO] InscripcionesAbiertas: periodo=" +
            guardado.getCodigo() +
            " | inicio=" + guardado.getFechaInicio() +
            " | fin=" + guardado.getFechaFin() +
            " | matricula_desde=" + guardado.getFechaInicioMatricula());

        return PeriodoResponse.from(guardado);
    }
}
