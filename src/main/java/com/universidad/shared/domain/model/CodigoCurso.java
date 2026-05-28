package com.universidad.shared.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * VALUE OBJECT: CodigoCurso
 *
 * Identificador externo y estable de un curso en el catálogo académico.
 * Inmutable. Formato: letras mayúsculas + números, 4-10 caracteres.
 * Ejemplo: "CS101", "MAT201", "FIS103"
 *
 * Lenguaje Ubicuo: el "código de curso" es el término que usan
 * tanto el área académica como el equipo técnico.
 */
@Getter
@EqualsAndHashCode
public final class CodigoCurso {

    private final String valor;

    private CodigoCurso(String valor) {
        validar(valor);
        this.valor = valor.toUpperCase().trim();
    }

    public static CodigoCurso de(String valor) {
        return new CodigoCurso(valor);
    }

    private void validar(String v) {
        if (v == null || v.isBlank())
            throw new IllegalArgumentException("El código del curso no puede estar vacío");
        if (v.trim().length() < 3 || v.trim().length() > 15)
            throw new IllegalArgumentException(
                "Código inválido '" + v + "': debe tener entre 3 y 15 caracteres");
    }

    @Override
    public String toString() { return valor; }
}
