package com.universidad.coursecatalog.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDate;

/**
 * COMMAND: abrir un nuevo periodo académico.
 * Evento resultante: InscripcionesAbiertas
 */
@Getter
@AllArgsConstructor
public class AbrirPeriodoCommand {
    private final String codigo;
    private final LocalDate fechaInicio;
}
