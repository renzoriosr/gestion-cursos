package com.universidad.coursecatalog.application.usecase;

import com.universidad.coursecatalog.application.dto.CursoResponse;
import com.universidad.coursecatalog.domain.exception.CursoNoEncontradoException;
import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.domain.repository.CursoRepository;
import lombok.RequiredArgsConstructor;

/**
 * USE CASE: Consultar Vacantes
 *
 * Evento de dominio: VacantesConsultadas
 * Devuelve el estado actual de cupo de un curso.
 */
@RequiredArgsConstructor
public class ConsultarVacantesUseCase {

    private final CursoRepository cursoRepository;

    public CursoResponse execute(String codigoCurso) {
        Curso curso = cursoRepository.findByCodigo(codigoCurso)
            .orElseThrow(() -> new CursoNoEncontradoException(codigoCurso));

        System.out.println("[EVENTO] VacantesConsultadas: " +
            codigoCurso + " → " + curso.getVacantesDisponibles() + " disponibles");

        return CursoResponse.from(curso);
    }
}
