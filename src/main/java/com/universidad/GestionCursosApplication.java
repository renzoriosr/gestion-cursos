package com.universidad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bounded Context: Gestión de Cursos (Course Catalog) — Supporting
 *
 * Eventos de dominio cubiertos:
 *   CursoCreado           → POST /api/cursos
 *   PrerrequisitosAsignados → POST /api/cursos/{codigo}/prerrequisitos
 *   InscripcionesAbiertas   → POST /api/periodos
 *   VacantesConsultadas     → GET  /api/cursos/{codigo}/vacantes
 *
 * Arquitectura: DDD + Clean Architecture (múltiples capas)
 *   domain      → modelos, repositorios (interfaces), excepciones
 *   application → use cases, DTOs/commands
 *   infrastructure → JPA entities, adapters, mappers, REST controllers
 */
@SpringBootApplication
public class GestionCursosApplication {
    public static void main(String[] args) {
        SpringApplication.run(GestionCursosApplication.class, args);
    }
}
