package com.universidad.coursecatalog.domain.model;

/**
 * Lenguaje Ubicuo: ciclo de vida de un periodo académico.
 * MATRICULA_ABIERTA → los 15 días previos al inicio
 * EN_CURSO          → clases en marcha
 * FINALIZADO        → ciclo cerrado
 */
public enum EstadoPeriodo {
    MATRICULA_ABIERTA,
    EN_CURSO,
    FINALIZADO
}
