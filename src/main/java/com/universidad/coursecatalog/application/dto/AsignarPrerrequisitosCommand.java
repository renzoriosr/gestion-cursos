package com.universidad.coursecatalog.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.List;

/**
 * COMMAND: asignar o reemplazar prerrequisitos de un curso.
 * Evento resultante: PrerrequisitosAsignados
 */
@Getter
@AllArgsConstructor
public class AsignarPrerrequisitosCommand {
    private final String codigoCurso;
    private final List<String> codigosPrerrequisitos;
}
