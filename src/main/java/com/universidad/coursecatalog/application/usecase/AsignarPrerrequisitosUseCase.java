package com.universidad.coursecatalog.application.usecase;

import com.universidad.coursecatalog.application.dto.AsignarPrerrequisitosCommand;
import com.universidad.coursecatalog.application.dto.CursoResponse;
import com.universidad.coursecatalog.domain.exception.CursoNoEncontradoException;
import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.domain.repository.CursoRepository;
import lombok.RequiredArgsConstructor;

/**
 * USE CASE: Asignar Prerrequisitos
 *
 * Evento de dominio: PrerrequisitosAsignados
 *
 * Permite actualizar los prerrequisitos de un curso existente.
 * Reemplaza la lista completa (no agrega uno a uno).
 */
@RequiredArgsConstructor
public class AsignarPrerrequisitosUseCase {

    private final CursoRepository cursoRepository;

    public CursoResponse execute(AsignarPrerrequisitosCommand cmd) {

        Curso curso = cursoRepository.findByCodigo(cmd.getCodigoCurso())
            .orElseThrow(() -> new CursoNoEncontradoException(cmd.getCodigoCurso()));

        // Lógica de dominio en el aggregate
        curso.asignarPrerrequisitos(cmd.getCodigosPrerrequisitos());

        Curso actualizado = cursoRepository.save(curso);
        System.out.println("[EVENTO] PrerrequisitosAsignados: " +
            actualizado.getCodigoStr() + " → " + actualizado.getCodigosPrerrequisitosStr());

        return CursoResponse.from(actualizado);
    }
}
