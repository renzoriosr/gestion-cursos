package com.universidad.coursecatalog.application.dto;

import com.universidad.coursecatalog.domain.model.PeriodoAcademico;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDate;

@Getter
@Builder
public class PeriodoResponse {
    private Long id;
    private String codigo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaInicioMatricula;
    private String estado;
    private int semanaActual;

    public static PeriodoResponse from(PeriodoAcademico p) {
        return PeriodoResponse.builder()
            .id(p.getId())
            .codigo(p.getCodigo())
            .fechaInicio(p.getFechaInicio())
            .fechaFin(p.getFechaFin())
            .fechaInicioMatricula(p.getFechaInicioMatricula())
            .estado(p.getEstado().name())
            .semanaActual(p.semanaActual())
            .build();
    }
}
