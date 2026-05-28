package com.universidad.coursecatalog.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

/**
 * COMMAND: datos necesarios para crear un curso.
 * Evento resultante: CursoCreado
 */
@Getter
@AllArgsConstructor
public class CrearCursoCommand {
    private final String codigo;
    private final String nombre;
    private final int creditos;
    private final int cupoMaximo;
    private final List<String> codigosPrerrequisitos; // puede ser vacío
}
