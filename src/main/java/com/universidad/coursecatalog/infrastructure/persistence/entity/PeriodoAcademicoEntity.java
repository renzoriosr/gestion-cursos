package com.universidad.coursecatalog.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "periodos_academicos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeriodoAcademicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo", unique = true, nullable = false, length = 20)
    private String codigo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "fecha_inicio_matricula", nullable = false)
    private LocalDate fechaInicioMatricula;

    @Column(name = "estado", nullable = false, length = 30)
    private String estado;   // EstadoPeriodo.name()
}
