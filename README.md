# Gestión de Cursos — Clean Architecture + DDD

> **Curso:** Arquitectura de Software — Tecsup Módulo 3
> **Docente:** Ing. Jaime Gómez Marín
> **Bounded Context:** Course Catalog (Supporting)

---

## Eventos de Dominio cubiertos

| Evento DDD              | HTTP Endpoint                              |
|-------------------------|--------------------------------------------|
| `CursoCreado`           | `POST /api/cursos`                         |
| `PrerrequisitosAsignados` | `POST /api/cursos/{codigo}/prerrequisitos` |
| `InscripcionesAbiertas` | `POST /api/periodos`                       |
| `VacantesConsultadas`   | `GET  /api/cursos/{codigo}/vacantes`       |

---

## Estructura (Clean Architecture)

```
src/main/java/com/universidad/
├── shared/
│   └── domain/
│       ├── exception/DomainException.java      ← base de excepciones
│       └── model/CodigoCurso.java              ← Value Object compartido
│
└── coursecatalog/
    ├── domain/                                 ← CAPA 1: núcleo puro
    │   ├── model/
    │   │   ├── Curso.java                      ← Aggregate Root
    │   │   ├── PeriodoAcademico.java           ← Aggregate Root
    │   │   ├── EstadoCurso.java
    │   │   └── EstadoPeriodo.java
    │   ├── repository/
    │   │   ├── CursoRepository.java            ← interfaz (sin JPA)
    │   │   └── PeriodoAcademicoRepository.java
    │   └── exception/
    │       ├── CupoInsuficienteException.java
    │       ├── CursoNoEncontradoException.java
    │       ├── CursoYaCerradoException.java
    │       ├── CursoYaExisteException.java
    │       └── PeriodoNoAbiertoeException.java
    │
    ├── application/                            ← CAPA 2: casos de uso
    │   ├── usecase/
    │   │   ├── CrearCursoUseCase.java          → CursoCreado
    │   │   ├── AsignarPrerrequisitosUseCase.java → PrerrequisitosAsignados
    │   │   ├── AbrirPeriodoUseCase.java        → InscripcionesAbiertas
    │   │   ├── ConsultarVacantesUseCase.java   → VacantesConsultadas
    │   │   ├── ListarTodosCursosUseCase.java
    │   │   └── ListarCursosActivosUseCase.java
    │   └── dto/
    │       ├── CrearCursoCommand.java
    │       ├── AsignarPrerrequisitosCommand.java
    │       ├── AbrirPeriodoCommand.java
    │       ├── CursoResponse.java
    │       └── PeriodoResponse.java
    │
    └── infrastructure/                         ← CAPA 3: detalles técnicos
        ├── persistence/
        │   ├── entity/         ← JPA entities (separadas del dominio)
        │   ├── repository/     ← Spring Data JPA interfaces
        │   ├── mapper/         ← MapStruct (dominio ↔ entity)
        │   └── adapter/        ← implementan CursoRepository del dominio
        ├── web/
        │   ├── controller/     ← REST controllers + GlobalExceptionHandler
        │   └── dto/            ← request bodies con validación @Valid
        └── config/
            └── BeanConfiguration.java          ← wire de use cases
```

---

## Prerequisitos

- Java 17
- Maven 3.9+
- PostgreSQL 14+

```sql
CREATE DATABASE gestion_cursos_db;
```

## Ejecutar

```bash
mvn spring-boot:run
```

## Ejemplos de uso

```bash
# CursoCreado
curl -X POST http://localhost:8080/api/cursos \
  -H "Content-Type: application/json" \
  -d '{"codigo":"CS101","nombre":"Programación I","creditos":4,"cupoMaximo":30}'

# PrerrequisitosAsignados
curl -X POST http://localhost:8080/api/cursos/CS201/prerrequisitos \
  -H "Content-Type: application/json" \
  -d '{"codigosPrerrequisitos":["CS101","MAT101"]}'

# InscripcionesAbiertas
curl -X POST http://localhost:8080/api/periodos \
  -H "Content-Type: application/json" \
  -d '{"codigo":"2025-I","fechaInicio":"2025-03-17"}'

# VacantesConsultadas
curl http://localhost:8080/api/cursos/CS101/vacantes
```

## Tests

```bash
mvn test
```
