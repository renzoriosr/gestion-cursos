package com.universidad.coursecatalog.domain.model;

/**
 * Lenguaje Ubicuo: estados posibles de un curso en el catálogo.
 * ACTIVO    → puede recibir inscripciones
 * CERRADO   → no acepta más inscripciones (cupo agotado o decisión académica)
 */
public enum EstadoCurso {
    ACTIVO,
    CERRADO
}
