package com.universidad.coursecatalog.application.usecase;

import com.universidad.coursecatalog.application.dto.CrearCursoCommand;
import com.universidad.coursecatalog.application.dto.CursoResponse;
import com.universidad.coursecatalog.domain.exception.CursoYaExisteException;
import com.universidad.coursecatalog.domain.model.Curso;
import com.universidad.coursecatalog.domain.repository.CursoRepository;
import lombok.RequiredArgsConstructor;

/**
 * Evento de dominio: CursoCreado
 *
 * Reglas:
 *  - El código debe ser único en el catálogo
 *  - Si se pasan prerrequisitos, se asignan al crearlo
 */
@RequiredArgsConstructor
public class CrearCursoUseCase {

    private final CursoRepository cursoRepository;

    public CursoResponse execute(CrearCursoCommand command) {

        // Regla de negocio: código único
        if (cursoRepository.existsByCodigo(command.getCodigo()))
            throw new CursoYaExisteException(command.getCodigo());

        // Crear aggregate (constructor hace validaciones internas)
        Curso curso = new Curso(
            command.getCodigo(),
            command.getNombre(),
            command.getCreditos(),
            command.getCupoMaximo()
        );

        // Asignar prerrequisitos si los hay (evento: PrerrequisitosAsignados)
        if (command.getCodigosPrerrequisitos() != null && !command.getCodigosPrerrequisitos().isEmpty()) {
            curso.asignarPrerrequisitos(command.getCodigosPrerrequisitos());
            System.out.println("[EVENTO] PrerrequisitosAsignados: " +
                command.getCodigo() + " requiere " + command.getCodigosPrerrequisitos());
        }

        Curso cursoCreado = cursoRepository.save(curso);
        System.out.println("[EVENTO] CursoCreado: " + cursoCreado.getCodigoStr() +
            " | créditos=" + cursoCreado.getCreditos() +
            " | cupo=" + cursoCreado.getCupoMaximo());

        return CursoResponse.from(cursoCreado);
    }
}
