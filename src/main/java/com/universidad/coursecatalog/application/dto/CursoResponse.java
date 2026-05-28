package com.universidad.coursecatalog.application.dto;

import com.universidad.coursecatalog.domain.model.Curso;
import lombok.Builder;
import lombok.Getter;
import java.util.List;

@Getter
@Builder
public class CursoResponse {
    private Long id;
    private String codigo;
    private String nombre;
    private int creditos;
    private int cupoMaximo;
    private int vacantesDisponibles;
    private boolean cupoDisponible;
    private String estado;
    private List<String> prerrequisitos;

    public static CursoResponse from(Curso c) {
        return CursoResponse.builder()
            .id(c.getId())
            .codigo(c.getCodigoStr())
            .nombre(c.getNombre())
            .creditos(c.getCreditos())
            .cupoMaximo(c.getCupoMaximo())
            .vacantesDisponibles(c.getVacantesDisponibles())
            .cupoDisponible(c.tieneCupoDisponible())
            .estado(c.getEstado().name())
            .prerrequisitos(c.getCodigosPrerrequisitosStr())
            .build();
    }
}
