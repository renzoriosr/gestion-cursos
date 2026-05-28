package com.universidad.coursecatalog.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JPA ENTITY: tabla `cursos`
 *
 * Separada del aggregate Curso (dominio).
 */
@Entity
@Table(name = "cursos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo", unique = true, nullable = false, length = 15)
    private String codigo;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "creditos", nullable = false)
    private int creditos;

    @Column(name = "cupo_maximo", nullable = false)
    private int cupoMaximo;

    @Column(name = "vacantes_disponibles", nullable = false)
    private int vacantesDisponibles;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado;   // EstadoCurso.name()

    /**
     * Prerrequisitos como colección de códigos String.
     * Se mapean a la tabla `curso_prerrequisitos`.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "curso_prerrequisitos",
        joinColumns = @JoinColumn(name = "curso_id")
    )
    @Column(name = "codigo_prerrequisito", length = 15)
    @Builder.Default
    private List<String> codigosPrerrequisitos = new ArrayList<>();
}
