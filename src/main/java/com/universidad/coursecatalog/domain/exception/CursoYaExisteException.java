package com.universidad.coursecatalog.domain.exception;

import com.universidad.shared.domain.exception.DomainException;

public class CursoYaExisteException extends DomainException {
    public CursoYaExisteException(String codigo) {
        super("Ya existe un curso con el código '" + codigo + "' en el catálogo");
    }
}
