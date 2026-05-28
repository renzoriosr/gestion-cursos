package com.universidad.coursecatalog.domain.model;

import com.universidad.shared.domain.model.CodigoCurso;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * AGGREGATE ROOT: Curso
 *
 * Responsabilidades:
 *  - Custodiar el cupo (vacantesDisponibles >= 0 siempre)
 *  - Manejar la lista de prerrequisitos
 *  - Controlar su propio estado (ACTIVO / CERRADO)
 *
 * Invariantes:
 *  - vacantesDisponibles >= 0 y <= cupoMaximo
 *  - creditos > 0
 *  - codigo único en el sistema
 *
 * Eventos de dominio generados:
 *  - CursoCreado             (constructor)
 *  - PrerrequisitosAsignados (asignarPrerrequisitos)
 *  - VacantesConsultadas     (getVacantesDisponibles — read)
 */
@Getter
public class Curso {

    private Long id;
    private CodigoCurso codigo;         // Value Object
    private String nombre;
    private int creditos;
    private int cupoMaximo;
    private int vacantesDisponibles;
    private EstadoCurso estado;
    private final List<CodigoCurso> prerrequisitos = new ArrayList<>();

    // ── Constructor: crear nuevo curso ────────────────────────────────────
    public Curso(String codigo, String nombre, int creditos, int cupoMaximo) {
        this.codigo              = CodigoCurso.de(codigo);
        this.nombre              = validarNombre(nombre);
        this.creditos            = validarCreditos(creditos);
        this.cupoMaximo          = validarCupo(cupoMaximo);
        this.vacantesDisponibles = cupoMaximo;
        this.estado              = EstadoCurso.ACTIVO;
    }

    // ── Constructor: reconstruir desde BD (usado por MapStruct) ──────────
    public Curso(Long id, String codigo, String nombre, int creditos,
                 int cupoMaximo, int vacantesDisponibles, EstadoCurso estado,
                 List<String> codigosPrerrequisitos) {
        this.id                  = id;
        this.codigo              = CodigoCurso.de(codigo);
        this.nombre              = nombre;
        this.creditos            = creditos;
        this.cupoMaximo          = cupoMaximo;
        this.vacantesDisponibles = vacantesDisponibles;
        this.estado              = estado;
        if (codigosPrerrequisitos != null)
            codigosPrerrequisitos.forEach(c -> this.prerrequisitos.add(CodigoCurso.de(c)));
    }

    // Constructor protegido para JPA
    protected Curso() {}

    // ── Comportamiento del dominio ────────────────────────────────────────

    /**
     * Asigna los prerrequisitos del curso.
     * Evento resultante: PrerrequisitosAsignados
     */
    public void asignarPrerrequisitos(List<String> codigos) {
        if (codigos == null || codigos.isEmpty()) return;
        this.prerrequisitos.clear();
        codigos.forEach(c -> this.prerrequisitos.add(CodigoCurso.de(c)));
    }

    /** true si el curso tiene al menos una vacante libre */
    public boolean tieneCupoDisponible() {
        return vacantesDisponibles > 0 && estado == EstadoCurso.ACTIVO;
    }

    /** Expone códigos como Strings para la capa de infraestructura */
    public List<String> getCodigosPrerrequisitosStr() {
        return prerrequisitos.stream()
            .map(CodigoCurso::getValor)
            .toList();
    }

    public String getCodigoStr() { return codigo.getValor(); }

    // ── Validaciones internas ─────────────────────────────────────────────
    private String validarNombre(String n) {
        if (n == null || n.isBlank())
            throw new IllegalArgumentException("El nombre del curso es requerido");
        return n.trim();
    }
    private int validarCreditos(int c) {
        if (c <= 0) throw new IllegalArgumentException("Los créditos deben ser > 0");
        return c;
    }
    private int validarCupo(int c) {
        if (c <= 0) throw new IllegalArgumentException("El cupo máximo debe ser > 0");
        return c;
    }
}
