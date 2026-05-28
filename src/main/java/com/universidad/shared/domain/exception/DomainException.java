package com.universidad.shared.domain.exception;

/**
 * BASE: DomainException
 *
 * Todas las excepciones del dominio extienden esta clase.
 * No depende de Spring ni de ningún framework.
 * Patrón idéntico al banco digital de referencia.
 */
public abstract class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}
