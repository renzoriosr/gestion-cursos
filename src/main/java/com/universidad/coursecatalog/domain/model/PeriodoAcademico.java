package com.universidad.coursecatalog.domain.model;

import lombok.Getter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * AGGREGATE ROOT: PeriodoAcademico
 *
 * Define el marco temporal del ciclo lectivo (16 semanas).
 *
 * Invariantes:
 *  - fechaInicio < fechaFin
 *  - fechaInicioMatricula = fechaInicio - 15 días (automático)
 *  - duración exacta de 16 semanas (112 días)
 *
 * Evento de dominio:
 *  - InscripcionesAbiertas (constructor / abrirMatricula)
 */
@Getter
public class PeriodoAcademico {

    private Long id;
    private String codigo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaInicioMatricula;
    private EstadoPeriodo estado;

    // ── Constructor: abrir un nuevo periodo ──────────────────────────────
    public PeriodoAcademico(String codigo, LocalDate fechaInicio) {
        validarCodigo(codigo);
        if (fechaInicio == null) throw new IllegalArgumentException("Fecha de inicio requerida");

        this.codigo               = codigo.trim().toUpperCase();
        this.fechaInicio          = fechaInicio;
        this.fechaFin             = fechaInicio.plusWeeks(16);          // 16 semanas
        this.fechaInicioMatricula = fechaInicio.minusDays(15);          // Regla de negocio
        this.estado               = EstadoPeriodo.MATRICULA_ABIERTA;
    }

    // ── Constructor: reconstruir desde BD ────────────────────────────────
    public PeriodoAcademico(Long id, String codigo, LocalDate fechaInicio,
                            LocalDate fechaFin, LocalDate fechaInicioMatricula,
                            EstadoPeriodo estado) {
        this.id                   = id;
        this.codigo               = codigo;
        this.fechaInicio          = fechaInicio;
        this.fechaFin             = fechaFin;
        this.fechaInicioMatricula = fechaInicioMatricula;
        this.estado               = estado;
    }

    protected PeriodoAcademico() {}

    // ── Comportamiento ────────────────────────────────────────────────────

    /**
     * Devuelve la semana actual del periodo (1-16).
     * Usado por el BC de Enrollment para controlar retiros.
     */
    public int semanaActual() {
        if (estado == EstadoPeriodo.MATRICULA_ABIERTA) return 0;
        long dias = ChronoUnit.DAYS.between(fechaInicio, LocalDate.now());
        return (int) Math.min(16, Math.max(1, (dias / 7) + 1));
    }

    private void validarCodigo(String c) {
        if (c == null || c.isBlank())
            throw new IllegalArgumentException("Código del periodo requerido");
    }
}
