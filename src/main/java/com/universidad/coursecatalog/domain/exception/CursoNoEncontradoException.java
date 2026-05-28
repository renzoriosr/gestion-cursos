package com.universidad.coursecatalog.domain.exception;

import com.universidad.shared.domain.exception.DomainException;

/** Se lanza cuando se busca un curso que no existe en el catálogo */
public class CursoNoEncontradoException extends DomainException {
    public CursoNoEncontradoException(String codigo) {
        super("Curso con código '" + codigo + "' no encontrado en el catálogo");
    }
}
